const URL = "http://localhost:8080/api/v1/allocations";


const ALLOCATION_URL = "http://localhost:8080/api/v1/allocations";
const INVESTOR_URL = "http://localhost:8080/api/v1/investors";
const FUND_URL = "http://localhost:8080/api/v1/funds";
document.addEventListener("DOMContentLoaded", () => {

    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4) {
            let allocations = JSON.parse(xhr.responseText);
            allocations.forEach((data) => addAllocationsToPage(data));
        }
    }
    xhr.open("GET", URL);
    xhr.send();

    populateInvestorDropdowns();
    populateFundDropdowns();
    const createAllocationBtn = document.getElementById("createAllocationBtn");
    const createAllocationSection = document.getElementById("createAllocationSection");
    const cancelBtn = document.getElementById("cancelBtn");
    const createAllocationForm = document.getElementById("createAllocationForm");
    const updateAllocationSection = document.getElementById("updateAllocationSection");
    const closeUpdateModal = document.getElementById("closeUpdateModal");
    const cancelUpdateBtn = document.getElementById("cancelUpdateBtn");
    const updateAllocationForm = document.getElementById("updateAllocationForm");

    createAllocationBtn.addEventListener("click", () => {
        createAllocationSection.classList.remove("hidden");
    });

    function closeModalFn() {
        createAllocationSection.classList.add("hidden");
        createAllocationForm.reset();
    }

    cancelBtn.addEventListener("click", closeModalFn);

    createAllocationSection.addEventListener("click", (e) => {
        if (e.target === createAllocationSection) closeModalFn();
    });

    createAllocationForm.addEventListener("submit", (e) => {
        e.preventDefault();

        const newAllocation = {
            investor: { investor_id: parseInt(document.getElementById("investor_select").value) },
            fund: { fund_id: parseInt(document.getElementById("fund_select").value) },
            commitedCapital: parseFloat(document.getElementById("commitedCapital").value),
            allocationStatus: document.getElementById("allocationStatus").value,
            allocationDate: new Date().toISOString().slice(0, 10),
            updatedAt: new Date().toTimeString().slice(0, 8)
        };


        let xhr = new XMLHttpRequest();
        xhr.onreadystatechange = () => {
            if (xhr.readyState === 4 && xhr.status === 200) {
                addAllocationsToPage(JSON.parse(xhr.responseText));
                closeModalFn();
            }

        };

        xhr.open("POST", URL);
        xhr.setRequestHeader("Content-Type", "application/json");
        xhr.send(JSON.stringify(newAllocation));
    });




    function closeUpdateModalFn() {
        updateAllocationSection.classList.add("hidden");
        updateAllocationForm.reset();
    }

    closeUpdateModal.addEventListener("click", closeUpdateModalFn);
    cancelUpdateBtn.addEventListener("click", closeUpdateModalFn);

    updateAllocationSection.addEventListener("click", (e) => {
        if (e.target === updateAllocationSection) closeUpdateModalFn();
    });

    updateAllocationForm.addEventListener("submit", (e) => {
        e.preventDefault();

        const id = updateAllocationForm.dataset.allocationId;

        const updatedAllocation = {
            investor: { investor_id: parseInt(document.getElementById("update_investor_select").value) },
            fund: { fund_id: parseInt(document.getElementById("update_fund_select").value) },
            commitedCapital: parseFloat(document.getElementById("update_commitedCapital").value),
            allocationStatus: document.getElementById("update_allocationStatus").value,
            allocationDate: new Date().toISOString().slice(0, 10),
            updatedAt: new Date().toTimeString().slice(0, 8)
        };

        let xhr = new XMLHttpRequest();
        xhr.onreadystatechange = () => {
            if (xhr.readyState === 4 && xhr.status === 200) {
                const updatedCard = document.getElementById(`allocation-${id}`);
                const updated = JSON.parse(xhr.responseText);
                updatedCard.querySelector(".card-title").textContent = `Allocation #${id}`;
                updatedCard.querySelectorAll(".list-group-item")[0].textContent = `Committed Capital: $${updatedAllocation.commitedCapital}`;
                updatedCard.querySelectorAll(".list-group-item")[1].textContent = `Status: ${updatedAllocation.allocationStatus}`;
                updatedCard.querySelectorAll(".list-group-item")[2].textContent = `Date: ${updatedAllocation.allocationDate}`;
                closeUpdateModalFn();
            }
        };

        xhr.open("PUT", `${ALLOCATION_URL}/${id}`);
        xhr.setRequestHeader("Content-Type", "application/json");
        xhr.send(JSON.stringify(updatedAllocation));
    });

});



function addAllocationsToPage(allocation) {
    const allAllocations = document.getElementById("allAllocations");
    const allocationSection = document.createElement("section");
    allocationSection.classList.add("testClassAllocation");
    allocationSection.id = `allocation-${allocation.id}`;

    allocationSection.classList.add("testClassAllocation");

    allocationSection.innerHTML = `
        <div class="card" style="width: 21rem">
            <div class="card-header custom-header-footer">
                <h5 class="card-title">Allocation #${allocation.id}</h5>
            </div>
            <ul class="list-group list-group-flush">
                <li class="list-group-item custom-body">Status ${allocation.allocationStatus}</li>
                <li class="list-group-item custom-body">Committed Capital: $${allocation.commitedCapital}</li>
                <li class="list-group-item custom-body">Code Created: ${allocation.allocationDate}</li>

            </ul>
            <div class="card-footer custom-header-footer">
                <button onclick="updateAllocation(${allocation.id})" type="button" class="btn btn-primary">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-pencil" viewBox="0 0 16 16">
                        <path d="M12.146.146a.5.5 0 0 1 .708 0l3 3a.5.5 0 0 1 0 .708l-10 10a.5.5 0 0 1-.168.11l-5 2a.5.5 0 0 1-.65-.65l2-5a.5.5 0 0 1 .11-.168zM11.207 2.5 13.5 4.793 14.793 3.5 12.5 1.207zm1.586 3L10.5 3.207 4 9.707V10h.5a.5.5 0 0 1 .5.5v.5h.5a.5.5 0 0 1 .5.5v.5h.293zm-9.761 5.175-.106.106-1.528 3.821 3.821-1.528.106-.106A.5.5 0 0 1 5 12.5V12h-.5a.5.5 0 0 1-.5-.5V11h-.5a.5.5 0 0 1-.468-.325"/>
                    </svg>
                </button>
                <button onclick="deleteAllocation(${allocation.id})" type="button" class="btn btn-danger">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-trash" viewBox="0 0 16 16">
                        <path d="M5.5 5.5A.5.5 0 0 1 6 6v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5m2.5 0a.5.5 0 0 1 .5.5v6a.5.5 0 0 1-1 0V6a.5.5 0 0 1 .5-.5m3 .5a.5.5 0 0 0-1 0v6a.5.5 0 0 0 1 0z"/>
                        <path d="M14.5 3a1 1 0 0 1-1 1H13v9a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V4h-.5a1 1 0 0 1-1-1V2a1 1 0 0 1 1-1H6a1 1 0 0 1 1-1h2a1 1 0 0 1 1 1h3.5a1 1 0 0 1 1 1zM4.118 4 4 4.059V13a1 1 0 0 0 1 1h6a1 1 0 0 0 1-1V4.059L11.882 4zM2.5 3h11V2h-11z"/>
                    </svg>
                </button>
            </div>
        </div>
    `;

    allAllocations.appendChild(allocationSection);
}

function updateAllocation(id) {
    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const allocation = JSON.parse(xhr.responseText);

            document.getElementById("update_commitedCapital").value = allocation.commitedCapital;
            document.getElementById("update_allocationStatus").value = allocation.allocationStatus;



            document.getElementById("updateAllocationForm").dataset.allocationId = id;
            document.getElementById("updateAllocationSection").classList.remove("hidden");
        }
    };

    xhr.open("GET", `${ALLOCATION_URL}/${id}`);
    xhr.send();
}



function deleteAllocation(allocation_id) {
    if (!confirm("Are you sure you want to delete this allocation?")) return;

    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 204) {
            document.getElementById(`allocation-${allocation_id}`).remove();
        }
    };

    xhr.open("DELETE", `${URL}/${allocation_id}`);
    xhr.send();
}



function populateInvestorDropdowns() {
    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const investors = JSON.parse(xhr.responseText);
            const createSelect = document.getElementById("investor_select");
            const updateSelect = document.getElementById("update_investor_select");

            investors.forEach((investor) => {
                const option = `<option value="${investor.investor_id}">${investor.userEmail}</option>`;
                createSelect.innerHTML += option;
                updateSelect.innerHTML += option;
            });
        }
    };
    xhr.open("GET", INVESTOR_URL);
    xhr.send();
}

function populateFundDropdowns() {
    let xhr = new XMLHttpRequest();
    xhr.onreadystatechange = () => {
        if (xhr.readyState === 4 && xhr.status === 200) {
            const funds = JSON.parse(xhr.responseText);
            const createSelect = document.getElementById("fund_select");
            const updateSelect = document.getElementById("update_fund_select");

            funds.forEach((fund) => {
                const option = `<option value="${fund.fund_id}">${fund.fund_name}</option>`;
                createSelect.innerHTML += option;
                updateSelect.innerHTML += option;
            });
        }
    };
    xhr.open("GET", FUND_URL);
    xhr.send();
}

