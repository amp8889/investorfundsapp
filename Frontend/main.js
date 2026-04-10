const URL = "http://localhost:8080/api/v1/funds";
let allFundsData = []; 

document.addEventListener("DOMContentLoaded", () => {

    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4) {
            let funds = JSON.parse(xhr.responseText);
            funds.forEach((data) => addFundsToPage(data));
        }
    }
    xhr.open("GET", URL);
    xhr.send();

    const createFundBtn = document.getElementById("createFundBtn");
    const createFundSection = document.getElementById("createFundSection");
    const cancelBtn = document.getElementById("cancelBtn");
    const createFundForm = document.getElementById("createFundForm");
    const updateFundSection = document.getElementById("updateFundSection");
    const cancelUpdateBtn = document.getElementById("cancelUpdateBtn");
    const updateFundForm = document.getElementById("updateFundForm");

    document.getElementById("searchFunds").addEventListener("input", applyFilters);
    document.getElementById("filterStatus").addEventListener("change", applyFilters);
    document.getElementById("filterType").addEventListener("change", applyFilters);
    document.getElementById("fundsSort").addEventListener("change", applyFilters);


    createFundBtn.addEventListener("click", () => {
        createFundSection.classList.remove("hidden");
    });

    function closeModalFn() {
        createFundSection.classList.add("hidden");
        createFundForm.reset();
    }

    cancelBtn.addEventListener("click", closeModalFn);

    createFundSection.addEventListener("click", (e) => {
        if (e.target === createFundSection) closeModalFn();
    });

    createFundForm.addEventListener("submit", (e) => {
        e.preventDefault();

        const newFund = {
            fund_name: document.getElementById("fund_name").value,
            targetCapital: parseFloat(document.getElementById("targetCapital").value),
            currencyCode: document.getElementById("currencyCode").value.toUpperCase(),
            fundType: document.getElementById("fundType").value,
            fundStatus: document.getElementById("fundStatus").value,
            createdAt: new Date().toISOString().slice(0, 19)
        };

        let xhr = new XMLHttpRequest();
        xhr.onreadystatechange = () => {
            if (xhr.readyState === 4 && xhr.status === 200) {
                addFundsToPage(JSON.parse(xhr.responseText));
                closeModalFn();
            }
            else {xhr.status == 405}{
                console.error(error)
            }
        };

        xhr.open("POST", URL);
        xhr.setRequestHeader("Content-Type", "application/json");
        xhr.send(JSON.stringify(newFund));
    });




function closeUpdateModalFn() {
    updateFundSection.classList.add("hidden");
    updateFundForm.reset();
}

cancelUpdateBtn.addEventListener("click", closeUpdateModalFn);

updateFundSection.addEventListener("click", (e) => {
    if (e.target === updateFundSection) closeUpdateModalFn();
});

updateFundForm.addEventListener("submit", (e) => {
    e.preventDefault();

    const id = updateFundForm.dataset.fundId; 

    const updatedFund = {
        fund_name: document.getElementById("update_fund_name").value,
        targetCapital: parseFloat(document.getElementById("update_targetCapital").value),
        currencyCode: document.getElementById("update_currencyCode").value.toUpperCase(),
        fundType: document.getElementById("update_fundType").value,
        fundStatus: document.getElementById("update_fundStatus").value,
        createdAt: new Date().toISOString().slice(0, 19)
    };

    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const updatedCard = document.getElementById(`fund-${id}`);
            updatedCard.querySelector(".card-title").textContent = updatedFund.fund_name;
            updatedCard.querySelectorAll(".list-group-item")[0].textContent = `Target Capital: $${updatedFund.targetCapital}`;
            updatedCard.querySelectorAll(".list-group-item")[1].textContent = `Currency Code: ${updatedFund.currencyCode}`;
            updatedCard.querySelectorAll(".list-group-item")[2].textContent = `Status: ${updatedFund.fundStatus}`;
            updatedCard.querySelectorAll(".list-group-item")[3].textContent = `Type: ${updatedFund.fundType}`;
            closeUpdateModalFn();
        }
    };

    xhr.open("PUT", `${URL}/${id}`);
    xhr.setRequestHeader("Content-Type", "application/json");
    xhr.send(JSON.stringify(updatedFund));
});

});



function addFundsToPage(fund) {
    allFundsData.push(fund); 

    const allFunds = document.getElementById("allFunds");
    const fundSection = document.createElement("section");
    fundSection.classList.add("testClassFund");
    fundSection.id = `fund-${fund.fund_id}`;

    fundSection.classList.add("testClassFund");

    fundSection.innerHTML = `
        <div class="card" style="width: 21rem">
            <div class="card-header custom-header-footer">
                <h5 class="card-title">${fund.fund_name}</h5>
            </div>
            <ul class="list-group list-group-flush">
                <li class="list-group-item custom-body">Target Capital: $${fund.targetCapital}</li>
                <li class="list-group-item custom-body">Currency Code: ${fund.currencyCode}</li>
                <li class="list-group-item custom-body">Status: ${fund.fundStatus}</li>
                <li class="list-group-item custom-body">Type: ${fund.fundType}</li>
            </ul>
            <div class="card-footer custom-header-footer">
                <button onclick="updateFund(${fund.fund_id})" type="button" class="btn btn-dark">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-pencil" viewBox="0 0 16 16">
                        <path d="M12.146.146a.5.5 0 0 1 .708 0l3 3a.5.5 0 0 1 0 .708l-10 10a.5.5 0 0 1-.168.11l-5 2a.5.5 0 0 1-.65-.65l2-5a.5.5 0 0 1 .11-.168zM11.207 2.5 13.5 4.793 14.793 3.5 12.5 1.207zm1.586 3L10.5 3.207 4 9.707V10h.5a.5.5 0 0 1 .5.5v.5h.5a.5.5 0 0 1 .5.5v.5h.293zm-9.761 5.175-.106.106-1.528 3.821 3.821-1.528.106-.106A.5.5 0 0 1 5 12.5V12h-.5a.5.5 0 0 1-.5-.5V11h-.5a.5.5 0 0 1-.468-.325"/>
                    </svg>
                </button>
                <button onclick="deleteFund(${fund.fund_id})" type="button" class="btn btn-danger">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-trash" viewBox="0 0 16 16">
                        <path d="M5.5 5.5A.5.5 0 0 1 6 6v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5m2.5 0a.5.5 0 0 1 .5.5v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5m3 .5a.5.5 0 0 0-1 0v6a.5.5 0 0 0 1 0z"/>
                        <path d="M14.5 3a1 1 0 0 1-1 1H13v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V4h-.5a1 1 0 0 1-1-1V2a1 1 0 0 1 1-1H6a1 1 0 0 1 1-1h2a1 1 0 0 1 1 1h3.5a1 1 0 0 1 1 1zM4.118 4 4 4.059V13a1 1 0 0 0 1 1h6a1 1 0 0 0 1-1V4.059L11.882 4zM2.5 3h11V2h-11z"/>
                    </svg>
                </button>
            </div>
        </div>
    `;

    allFunds.appendChild(fundSection);
}

function updateFund(id) {
    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const fund = JSON.parse(xhr.responseText);

            document.getElementById("update_fund_name").value = fund.fund_name;
            document.getElementById("update_targetCapital").value = fund.targetCapital;
            document.getElementById("update_currencyCode").value = fund.currencyCode;
            document.getElementById("update_fundType").value = fund.fundType;
            document.getElementById("update_fundStatus").value = fund.fundStatus;

            document.getElementById("updateFundForm").dataset.fundId = id;

            document.getElementById("updateFundSection").classList.remove("hidden");
        }
    };

    xhr.open("GET", `${URL}/${id}`);
    xhr.send();
}



function deleteFund(id) {
    if (!confirm("Are you sure you want to delete this fund?")) return;

    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 204) {
            document.getElementById(`fund-${id}`).remove();
        }
    };

    xhr.open("DELETE", `${URL}/${id}`);
    xhr.send();
}




function applyFilters() {
    const search = document.getElementById("searchFunds").value.toLowerCase();
    const statusFilter = document.getElementById("filterStatus").value;
    const typeFilter = document.getElementById("filterType").value;
    const sortBy = document.getElementById("fundsSort").value;

    const snapshot = [...allFundsData];

    let filtered = [...snapshot];

    if (search) {
        filtered = filtered.filter(f =>
            f.fund_name.toLowerCase().includes(search)
        );
    }

    if (statusFilter !== "ALL") {
        filtered = filtered.filter(f => f.fundStatus === statusFilter);
    }

    if (typeFilter !== "ALL") {
        filtered = filtered.filter(f => f.fundType === typeFilter);
    }

    filtered.sort((a, b) => {
        switch (sortBy) {
            case "name":
                return a.fund_name.localeCompare(b.fund_name);
            case "capital":
                return b.targetCapital - a.targetCapital;
            case "currencyCode":
                return a.currencyCode.localeCompare(b.currencyCode);
            case "status":
                return a.fundStatus.localeCompare(b.fundStatus);
            case "mostRecent":
            default:
                return new Date(b.createdAt) - new Date(a.createdAt);
        }
    });

    document.getElementById("allFunds").innerHTML = "";
    allFundsData = []; 

    filtered.forEach(fund => addFundsToPage(fund));

    allFundsData = snapshot;

    document.getElementById("resultsCount").textContent =
        `Showing ${filtered.length} of ${snapshot.length} fund${snapshot.length !== 1 ? "s" : ""}`;
}

