const FUND_URL = "http://localhost:8080/api/v1/funds";
const INVESTOR_URL = "http://localhost:8080/api/v1/investors";
const ALLOCATION_URL = "http://localhost:8080/api/v1/allocations";

document.addEventListener("DOMContentLoaded", () => {

    
    const role = sessionStorage.getItem("userRole");
    const userEmail = sessionStorage.getItem("userEmail");

    if (!role || role !== "ADMIN") {
        window.location.href = "login.html";
        return;
    }

    document.getElementById("welcomeMessage").textContent = `Welcome, ${userEmail}`;

    
    document.getElementById("logoutBtn").addEventListener("click", () => {
        sessionStorage.clear();
        window.location.href = "login.html";
    });

    let funds = [];
    let investors = [];
    let allocations = [];
    let loadedCount = 0;

    function onAllLoaded() {
        loadedCount++;
        if (loadedCount === 3) {
            buildDashboard(funds, investors, allocations);
        }
    }

    let xhrFunds = new XMLHttpRequest();
    xhrFunds.onreadystatechange = () => {
        if (xhrFunds.readyState === 4 && xhrFunds.status === 200) {
            funds = JSON.parse(xhrFunds.responseText);
            onAllLoaded();
        }
    };
    xhrFunds.open("GET", FUND_URL);
    xhrFunds.send();

    let xhrInvestors = new XMLHttpRequest();
    xhrInvestors.onreadystatechange = () => {
        if (xhrInvestors.readyState === 4 && xhrInvestors.status === 200) {
            investors = JSON.parse(xhrInvestors.responseText);
            onAllLoaded();
        }
    };
    xhrInvestors.open("GET", INVESTOR_URL);
    xhrInvestors.send();

    let xhrAllocations = new XMLHttpRequest();
    xhrAllocations.onreadystatechange = () => {
        if (xhrAllocations.readyState === 4 && xhrAllocations.status === 200) {
            allocations = JSON.parse(xhrAllocations.responseText);
            onAllLoaded();
        }
    };
    xhrAllocations.open("GET", ALLOCATION_URL);
    xhrAllocations.send();

});

function buildDashboard(funds, investors, allocations) {

    const totalCapital = allocations.reduce((sum, a) => sum + a.commitedCapital, 0);
    document.getElementById("totalFunds").textContent = funds.length;
    document.getElementById("totalInvestors").textContent = investors.length;
    document.getElementById("totalCapital").textContent = `$${totalCapital.toLocaleString()}`;

    const container = document.getElementById("allFundCards");

    funds.forEach(fund => {

        const fundAllocations = allocations.filter(a => a.fundName === fund.fund_name);

        const uniqueInvestors = [...new Set(fundAllocations.map(a => a.investorEmail))];

        const fundTotal = fundAllocations.reduce((sum, a) => sum + a.commitedCapital, 0);

        const progressPercent = fund.targetCapital > 0
            ? Math.min(Math.round((fundTotal / fund.targetCapital) * 100), 100)
            : 0;

        const statusColor = fund.fundStatus === "OPEN" ? "bg-success"
            : fund.fundStatus === "CLOSED" ? "bg-danger"
            : "bg-secondary";

        const col = document.createElement("div");
        col.classList.add("col-md-6", "mb-4");

        col.innerHTML = `
            <div class="card h-100">
                <div class="card-header custom-header-footer d-flex justify-content-between align-items-center">
                    <h5 class="mb-0">${fund.fund_name}</h5>
                    <span class="badge ${statusColor}">${fund.fundStatus}</span>
                </div>
                <div class="card-body">
                    <div class="row text-center mb-3">
                        <div class="col">
                            <p class="text-muted mb-0" style="font-size: 13px;">Type</p>
                            <strong>${fund.fundType}</strong>
                        </div>
                        <div class="col">
                            <p class="text-muted mb-0" style="font-size: 13px;">Investors</p>
                            <strong>${uniqueInvestors.length}</strong>
                        </div>
                        <div class="col">
                            <p class="text-muted mb-0" style="font-size: 13px;">Currency</p>
                            <strong>${fund.currencyCode}</strong>
                        </div>
                    </div>
                    <div class="mb-2 d-flex justify-content-between">
                        <span style="font-size: 13px;" class="text-muted">Capital committed</span>
                        <span style="font-size: 13px;"><strong>$${fundTotal.toLocaleString()}</strong> of $${fund.targetCapital.toLocaleString()}</span>
                    </div>
                    <div class="progress" style="height: 8px;">
                        <div class="progress-bar ${progressPercent >= 100 ? 'bg-success' : 'bg-primary'}"
                             role="progressbar"
                             style="width: ${progressPercent}%"
                             aria-valuenow="${progressPercent}"
                             aria-valuemin="0"
                             aria-valuemax="100">
                        </div>
                    </div>
                    <p class="text-muted mt-1 mb-0" style="font-size: 12px;">${progressPercent}% of target reached</p>
                </div>
                <div class="card-footer custom-header-footer" style="font-size: 13px;">
                    Created: ${new Date(fund.createdAt).toLocaleDateString()}
                </div>
            </div>
        `;

        container.appendChild(col);
    });
}