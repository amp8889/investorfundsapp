const INVESTOR_URL = "http://localhost:8080/api/v1/investors";
const ALLOCATION_URL = "http://localhost:8080/api/v1/allocations";

document.addEventListener("DOMContentLoaded", () => {

    const role = sessionStorage.getItem("userRole");
    const userEmail = sessionStorage.getItem("userEmail");
    const userId = sessionStorage.getItem("userId");

    if (!role || role !== "USER") {
        window.location.href = "login.html";
        return;
    }

    document.getElementById("logoutBtn").addEventListener("click", () => {
        sessionStorage.clear();
        window.location.href = "login.html";
    });

    document.getElementById("welcomeMessage").textContent = `Welcome back, ${userEmail}!`;

    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const investors = JSON.parse(xhr.responseText);

            const investor = investors.find(inv => inv.userEmail === userEmail);

            if (!investor) {
                document.getElementById("investorSubtitle").textContent = "No investor profile found.";
                return;
            }

            fetchAllocationsForInvestor(investor);
        }
    };
    xhr.open("GET", INVESTOR_URL);
    xhr.send();
});

function fetchAllocationsForInvestor(investor) {
    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const allocations = JSON.parse(xhr.responseText);

            const myAllocations = allocations.filter(a => a.investorId === investor.investor_id);

            const totalInvested = myAllocations.reduce((sum, a) => sum + a.commitedCapital, 0);
            const uniqueFunds = [...new Set(myAllocations.map(a => a.fundName))];

            document.getElementById("totalInvested").textContent = `$${totalInvested.toLocaleString()}`;
            document.getElementById("totalFunds").textContent = uniqueFunds.length;
            document.getElementById("totalAllocations").textContent = myAllocations.length;

            const myFundsContainer = document.getElementById("myFunds");

            if (myAllocations.length === 0) {
                myFundsContainer.innerHTML = `<p class="text-muted">You have no active allocations.</p>`;
                return;
            }

            const groupedByFund = {};
            myAllocations.forEach(allocation => {
                const fundName = allocation.fundName || "Unknown Fund";
                if (!groupedByFund[fundName]) {
                    groupedByFund[fundName] = [];
                }
                groupedByFund[fundName].push(allocation);
            });

            Object.entries(groupedByFund).forEach(([fundName, fundAllocations]) => {
                const totalInFund = fundAllocations.reduce((sum, a) => sum + a.commitedCapital, 0);
                addFundCardToPage(fundName, fundAllocations, totalInFund, myFundsContainer);
            });
        }
    };
    xhr.open("GET", ALLOCATION_URL);
    xhr.send();
}

function addFundCardToPage(fundName, allocations, totalInFund, container) {

    const allocationRows = allocations.map(a => `
        <tr>
            <td>${a.allocationDate}</td>
            <td>$${a.commitedCapital.toLocaleString()}</td>
            <td>
                <span class="badge ${a.allocationStatus === 'ACTIVE' ? 'bg-success' : 
                                     a.allocationStatus === 'PENDING' ? 'bg-warning text-dark' : 'bg-secondary'}">
                    ${a.allocationStatus}
                </span>
            </td>
        </tr>
    `).join("");

    const col = document.createElement("div");
    col.classList.add("col-md-6", "mb-4");

    col.innerHTML = `
        <div class="card h-100">
            <div class="card-header custom-header-footer d-flex justify-content-between align-items-center">
                <h5 class="mb-0">${fundName}</h5>
                <span class="badge bg-primary">$${totalInFund.toLocaleString()} total</span>
            </div>
            <div class="card-body">
                <p class="text-muted mb-2">Allocation breakdown:</p>
                <table class="table table-sm">
                    <thead>
                        <tr>
                            <th>Date</th>
                            <th>Amount</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        ${allocationRows}
                    </tbody>
                </table>
            </div>
            <div class="card-footer custom-header-footer">
                ${allocations.length} allocation${allocations.length > 1 ? "s" : ""} in this fund
            </div>
        </div>
    `;

    container.appendChild(col);
}