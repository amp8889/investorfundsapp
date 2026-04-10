
const INVESTOR_URL = "http://localhost:8080/api/v1/investors";
let allInvestorsData = [];

document.addEventListener("DOMContentLoaded", () => {

    
    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4) {
            let investors = JSON.parse(xhr.responseText);
            investors.forEach((data) => addInvestorsToPage(data));
        }
    }
    xhr.open("GET", INVESTOR_URL);
    xhr.send();

    const createInvestorBtn = document.getElementById("createInvestorBtn");
    const createInvestorSection = document.getElementById("createInvestorSection");
    const cancelBtn = document.getElementById("cancelBtn");
    const createInvestorForm = document.getElementById("createInvestorForm");
    const updateInvestorSection = document.getElementById("updateInvestorSection");
    const closeUpdateModal = document.getElementById("closeUpdateModal");
    const cancelUpdateBtn = document.getElementById("cancelUpdateBtn");
    const updateInvestorForm = document.getElementById("updateInvestorForm");

    document.getElementById("searchInvestors").addEventListener("input", applyInvestorFilters);
    document.getElementById("filterType").addEventListener("change", applyInvestorFilters);
    document.getElementById("filterRisk").addEventListener("change", applyInvestorFilters);
    document.getElementById("investorsSort").addEventListener("change", applyInvestorFilters);

    createInvestorBtn.addEventListener("click", () => {
        createInvestorSection.classList.remove("hidden");
    });

    function closeModalFn() {
        createInvestorSection.classList.add("hidden");
        createInvestorForm.reset();
    }

    cancelBtn.addEventListener("click", closeModalFn);

    createInvestorSection.addEventListener("click", (e) => {
        if (e.target === createInvestorSection) closeModalFn();
    });

    createInvestorForm.addEventListener("submit", (e) => {
        e.preventDefault();

        const newInvestor = {
            country: document.getElementById("country").value,
            total_invested: document.getElementById("total_invested").value,
            investor_type: document.getElementById("investor_type").value,
            risk_tolerance: document.getElementById("risk_tolerance").value,
            userEmail: document.getElementById("userEmail").value,
            createdAt: new Date().toISOString().slice(0, 19)
        };

        let xhr = new XMLHttpRequest();
        xhr.onreadystatechange = () => {
            if (xhr.readyState === 4 && xhr.status === 200) {
                addInvestorsToPage(JSON.parse(xhr.responseText));
                closeModalFn();
            }
        };

        xhr.open("POST", INVESTOR_URL);
        xhr.setRequestHeader("Content-Type", "application/json");
        xhr.send(JSON.stringify(newInvestor));
    });




function closeUpdateModalFn() {
    updateInvestorSection.classList.add("hidden");
    updateInvestorForm.reset();
}

closeUpdateModal.addEventListener("click", closeUpdateModalFn);
cancelUpdateBtn.addEventListener("click", closeUpdateModalFn);

updateInvestorSection.addEventListener("click", (e) => {
    if (e.target === updateInvestorSection) closeUpdateModalFn();
});

updateInvestorForm.addEventListener("submit", (e) => {
    e.preventDefault();

    const id = updateInvestorForm.dataset.investorId; 

    const updatedInvestor = {
        country: document.getElementById("update_country").value,
        total_invested: parseFloat(document.getElementById("update_total_invested").value),
        risk_tolerance: document.getElementById("update_risk_tolerance").value,
        investor_type: document.getElementById("update_investor_type").value,
        userEmail: document.getElementById("update_userEmail").value,
            createdAt: new Date().toISOString().slice(0, 19)
        };

    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const updatedCard = document.getElementById(`investor-${id}`);
            updatedCard.querySelector(".card-title").textContent = updatedInvestor.userEmail;
            updatedCard.querySelectorAll(".list-group-item")[0].textContent = `Investor Type: ${updatedInvestor.investor_type}`;
            updatedCard.querySelectorAll(".list-group-item")[1].textContent = `Country: $${updatedInvestor.country}`;
            updatedCard.querySelectorAll(".list-group-item")[2].textContent = `Risk Tolerance: ${updatedInvestor.risk_tolerance}`;
            updatedCard.querySelectorAll(".list-group-item")[3].textContent = `Total Invested: ${updatedInvestor.total_invested}`;
            console.log(updateInvestor)
            closeUpdateModalFn();
        }
    };

    xhr.open("PUT", `${INVESTOR_URL}/${id}`);
    xhr.setRequestHeader("Content-Type", "application/json");
    xhr.send(JSON.stringify(updatedInvestor));
});

});








function addInvestorsToPage(investor, user) {
    allInvestorsData.push(investor);
    const allInvestors = document.getElementById("allInvestors");
    const investorSection = document.createElement("section");
    investorSection.classList.add("testClassInvestor");
    investorSection.id = `investor-${investor.investor_id}`;
    
    

    investorSection.innerHTML = `
        <div class="card" style="width: 21rem">
            <div class="card-header custom-header-footer">
                <h5 class="card-title">${investor.userEmail}</h5>
            </div>
            <ul class="list-group list-group-flush">
                <li class="list-group-item custom-body">Investor Type: ${investor.investor_type}</li>
                <li class="list-group-item custom-body">Country: ${investor.country}</li>
                <li class="list-group-item custom-body">Risk Tolerance: ${investor.risk_tolerance}</li>
                <li class="list-group-item custom-body">Total Invested: $${investor.total_invested}</li>


            </ul>
            <div class="card-footer custom-header-footer">
                <button onclick="updateInvestor(${investor.investor_id})" type="button" class="btn btn-primary">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-pencil" viewBox="0 0 16 16">
                        <path d="M12.146.146a.5.5 0 0 1 .708 0l3 3a.5.5 0 0 1 0 .708l-10 10a.5.5 0 0 1-.168.11l-5 2a.5.5 0 0 1-.65-.65l2-5a.5.5 0 0 1 .11-.168zM11.207 2.5 13.5 4.793 14.793 3.5 12.5 1.207zm1.586 3L10.5 3.207 4 9.707V10h.5a.5.5 0 0 1 .5.5v.5h.5a.5.5 0 0 1 .5.5v.5h.293zm-9.761 5.175-.106.106-1.528 3.821 3.821-1.528.106-.106A.5.5 0 0 1 5 12.5V12h-.5a.5.5 0 0 1-.5-.5V11h-.5a.5.5 0 0 1-.468-.325"/>
                    </svg>
                </button>
                <button onclick="deleteInvestor(${investor.investor_id})" type="button" class="btn btn-danger">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-trash" viewBox="0 0 16 16">
                        <path d="M5.5 5.5A.5.5 0 0 1 6 6v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5m2.5 0a.5.5 0 0 1 .5.5v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5m3 .5a.5.5 0 0 0-1 0v6a.5.5 0 0 0 1 0z"/>
                        <path d="M14.5 3a1 1 0 0 1-1 1H13v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V4h-.5a1 1 0 0 1-1-1V2a1 1 0 0 1 1-1H6a1 1 0 0 1 1-1h2a1 1 0 0 1 1 1h3.5a1 1 0 0 1 1 1zM4.118 4 4 4.059V13a1 1 0 0 0 1 1h6a1 1 0 0 0 1-1V4.059L11.882 4zM2.5 3h11V2h-11z"/>
                    </svg>
                </button>
            </div>
        </div>
    `;

    allInvestors.appendChild(investorSection);
}





function updateInvestor(id) {
    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const investor = JSON.parse(xhr.responseText);

            document.getElementById("update_country").value = investor.country;
            document.getElementById("update_total_invested").value = investor.total_invested;
            document.getElementById("update_userEmail").value = investor.userEmail;
            document.getElementById("update_investor_type").value = investor.investor_type;
            document.getElementById("update_risk_tolerance").value = investor.risk_tolerance;

            document.getElementById("updateInvestorForm").dataset.investorId = id;

            document.getElementById("updateInvestorSection").classList.remove("hidden");
        }
    };

    xhr.open("GET", `${INVESTOR_URL}/${id}`);
    xhr.send();
}









function deleteInvestor(id) {
    if (!confirm("Are you sure you want to delete this Investor?")) return;

    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 204) {
            document.getElementById(`investor-${id}`).remove();
        }
    };

    xhr.open("DELETE", `${INVESTOR_URL}/${id}`);
    xhr.send();
}



function applyInvestorFilters() {
    const search = document.getElementById("searchInvestors").value.toLowerCase();
    const typeFilter = document.getElementById("filterType").value;
    const riskFilter = document.getElementById("filterRisk").value;
    const sortBy = document.getElementById("investorsSort").value;

    const snapshot = [...allInvestorsData];

    let filtered = [...snapshot];

    if (search) {
        filtered = filtered.filter(i =>
            i.userEmail && i.userEmail.toLowerCase().includes(search)
        );
    }

    if (typeFilter !== "ALL") {
        filtered = filtered.filter(i => i.investor_type === typeFilter);
    }

    if (riskFilter !== "ALL") {
        filtered = filtered.filter(i => i.risk_tolerance === riskFilter);
    }

    filtered.sort((a, b) => {
        switch (sortBy) {
            case "email":
                return (a.userEmail || "").localeCompare(b.userEmail || "");
            case "totalInvested":
                return b.total_invested - a.total_invested;
            case "country":
                return a.country.localeCompare(b.country);
            case "type":
                return a.investor_type.localeCompare(b.investor_type);
            case "mostRecent":
            default:
                return new Date(b.joinedWhen) - new Date(a.joinedWhen);
        }
    });

    document.getElementById("allInvestors").innerHTML = "";
    allInvestorsData = [];

    filtered.forEach(investor => addInvestorsToPage(investor));

    allInvestorsData = snapshot;

    document.getElementById("resultsCount").textContent =
        `Showing ${filtered.length} of ${snapshot.length} investor${snapshot.length !== 1 ? "s" : ""}`;
}