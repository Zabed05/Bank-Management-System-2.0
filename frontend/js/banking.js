// Load Dashboard
const customerId = localStorage.getItem("customerId");

async function loadCustomerStats() {

    if (!customerId) {
        alert("Customer ID not found!");
        window.location.href = "customer-login.html";
        return;
    }

    try {
        const response = await fetch(
            `http://localhost:8080/api/dashboard/customer-stats/${customerId}`
        );

        if (!response.ok) {
            throw new Error("Failed to fetch customer accounts");
        }

        const accounts = await response.json();

        const container = document.getElementById("accountContainer");

        container.innerHTML = "";

        if (accounts.length === 0) {
            container.textContent = "No accounts found.";
            return;
        }

        accounts.forEach(account => {

            const accountCard = document.createElement("div");

            accountCard.className = "customer-account";

            accountCard.innerHTML = `
                <h3>Account Number: ${account.accountNumber} (${account.accountType})</h3>
                <h2>Available Balance : ₹${Number(account.balance).toFixed(2)}</h2>
            `;

            container.appendChild(accountCard);
        });

    } catch (error) {
        console.error(error);

        document.getElementById("accountContainer")
            .textContent = "Unable to load account information.";
    }
}

loadCustomerStats();

// Deposit
const depositForm = document.getElementById("depositForm");

if (depositForm) {
    depositForm.addEventListener("submit", function (event) {
        event.preventDefault();

        const accountNumber = document.getElementById("accountNumber").value;
        const amount = Number(document.getElementById("amount").value);
        const message = document.getElementById("depositMessage");

        if (amount <= 0) {
            message.textContent = "Please enter a valid amount.";
            return;
        }

        fetch(`http://localhost:8080/api/accounts/${accountNumber}/deposit`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ amount: amount })
        })
        .then(response => {
            if (!response.ok) {
                throw new Error("Deposit failed. Check your account number.");
            }
            return response.json();
        })
        .then(() => {
            message.textContent = "Money deposited successfully!";
            message.style.color = "green";
            depositForm.reset();
        })
        .catch(error => {
            message.textContent = error.message;
            message.style.color = "red";
        });
    });
}

// Withdraw
const withdrawForm = document.getElementById("withdrawForm");

if (withdrawForm) {
    withdrawForm.addEventListener("submit", function (event) {
        event.preventDefault();

        const accountNumber = document.getElementById("accountNumber").value;
        const amount = Number(document.getElementById("amount").value);
        const message = document.getElementById("withdrawMessage");

        if (amount <= 0) {
            message.textContent = "Please enter a valid amount.";
            message.style.color = "red";
            return;
        }

        fetch(`http://localhost:8080/api/accounts/${accountNumber}/withdraw`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ amount: amount })
        })
        .then(response => {
            if (!response.ok) {
                throw new Error("Withdrawal failed. Check your account balance.");
            }
            return response.json();
        })
        .then(() => {
            message.textContent = "Money withdrawn successfully!";
            message.style.color = "green";
            withdrawForm.reset();
        })
        .catch(error => {
            message.textContent = error.message;
            message.style.color = "red";
        });
    });
}


// Transfer Money

const transferForm = document.getElementById("transferForm");

if (transferForm) {
    transferForm.addEventListener("submit", function (event) {
        event.preventDefault();

        const senderAccountNumber =
            Number(document.getElementById("senderAccount").value);

        const receiverAccountNumber =
            Number(document.getElementById("receiverAccount").value);

        const amount =
            Number(document.getElementById("transferAmount").value);

        const message = document.getElementById("transferMessage");

        if (amount <= 0) {
            message.textContent = "Please enter a valid amount.";
            message.style.color = "red";
            return;
        }

        if (senderAccountNumber === receiverAccountNumber) {
            message.textContent = "Sender and receiver accounts cannot be the same.";
            message.style.color = "red";
            return;
        }

        fetch("http://localhost:8080/api/accounts/transfer", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                senderAccountNumber: senderAccountNumber,
                receiverAccountNumber: receiverAccountNumber,
                amount: amount
            })
        })
        .then(response => {
            if (!response.ok) {
                throw new Error("Transfer failed. Please check account details and balance.");
            }
            return response.text();
        })
        .then(() => {
            message.textContent = "Money transferred successfully!";
            message.style.color = "green";
            transferForm.reset();
        })
        .catch(error => {
            message.textContent = error.message;
            message.style.color = "red";
        });
    });
}

// Check Bank balance

const balanceForm = document.getElementById("balanceForm");

if (balanceForm) {
    balanceForm.addEventListener("submit", function (event) {
        event.preventDefault();

        const accountNumber = document.getElementById(
            "balanceAccountNumber"
        ).value;

        const result = document.getElementById("balanceResult");

        fetch(`http://localhost:8080/api/accounts/${accountNumber}`)
            .then(response => {
                if (!response.ok) {
                    throw new Error("Account not found.");
                }

                return response.json();
            })
            .then(account => {
                result.innerHTML = `
                    <div class="balance-card">
                        <h3>Account Balance</h3>
                        <p>Account Number: ${account.accountNumber}</p>
                        <h2>₹${Number(account.balance).toLocaleString("en-IN")}</h2>
                    </div>
                `;
            })
            .catch(error => {
                result.innerHTML = `
                    <p style="color: red; text-align:center;">${error.message}</p>
                `;
            });
    });
}