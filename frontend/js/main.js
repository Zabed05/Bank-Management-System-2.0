const accountForm = document.getElementById("accountForm");

if (accountForm) {
    accountForm.addEventListener("submit", function (event) {
        event.preventDefault();

        const customerName = document.getElementById("customerName").value.trim();
        const age = Number(document.getElementById("age").value);
        const phone = document.getElementById("phone").value.trim();
        const email = document.getElementById("email").value.trim();
        const accountType = document.getElementById("accountType").value;
        const initialBalance = Number(document.getElementById("initialBalance").value);

        // Validation
        if (customerName === "") {
            alert("Please enter customer name.");
            return;
        }

        if (age < 18) {
            alert("Customer must be at least 18 years old.");
            return;
        }

        if (!/^\d{10}$/.test(phone)) {
            alert("Please enter a valid 10-digit phone number.");
            return;
        }

        if (initialBalance < 0) {
            alert("Initial deposit cannot be negative.");
            return;
        }

        // Prepare Account Data
        const accountData = {
            customer: {
                name: customerName,
                age: age,
                phoneNumber: phone,
                email: email
            },
            accountType: accountType,
            initialBalance: initialBalance
        };

        // Send Data to Backend
        fetch("http://localhost:8080/api/accounts", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(accountData)
        })
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to create account");
            }
            return response.json();
        })
        .then(data => {
            alert("Account created successfully!");
            console.log("Created Account:", data);
            accountForm.reset();
        })
        .catch(error => {
            console.error("Error:", error);
            alert("Unable to create account. Please try again.");
        });

    });
}

// Login

const loginForm = document.getElementById("loginForm");

if (loginForm) {

    loginForm.addEventListener("submit", function (event) {
        event.preventDefault();

        const username = document.getElementById("username").value.trim();
        const password = document.getElementById("password").value.trim();

        // Identify login type
        const role = loginForm.dataset.role;

        // Set API endpoint and redirect page
        let apiUrl;
        let redirectPage;

        if (role === "admin") {
            apiUrl = "http://localhost:8080/api/auth/admin-login";
            redirectPage = "dashboard.html";
        }
        else if (role === "customer") {
            apiUrl = "http://localhost:8080/api/auth/customer-login";
            redirectPage = "customer-dashboard.html";
        }
        else {
            alert("Invalid login type");
            return;
        }

        fetch(apiUrl, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                username: username,
                password: password
            })
        })
        .then(response => {
            if (!response.ok) {
                throw new Error("Invalid username or password");
            }

            return response.text();
        })
        .then(message => {
            alert(message);

            if(role == "customer"){
                const customerId = localStorage.setItem("customerId", username);
            }
            window.location.href = redirectPage;
        })
        .catch(error => {
            alert(error.message);
        });
    });
}


// Logout
const logoutBtn = document.getElementById("logoutBtn");

if (logoutBtn) {
    logoutBtn.addEventListener("click", function () {
        const confirmLogout = confirm("Are you sure you want to logout?");

        if (confirmLogout) {
            window.location.href = "../../index.html";
        }
    });
}

//-------Account Search-------//
const accountSearch = document.getElementById("accountSearch");

if(accountSearch){
    accountSearch.addEventListener("input", function () {
        const searchValue = this.value.toLowerCase();
        const rows = document.querySelectorAll("tbody tr");

        rows.forEach(row => {
            const rowText = row.textContent.toLowerCase();

            // Filtering the rows
            row.style.display = rowText.includes(searchValue)
                ? "" 
                : "none";
        });
    });
}

//-------Customer Search-------//
const customerSearch = document.getElementById("customerSearch");

if (customerSearch) {
    customerSearch.addEventListener("input", function () {

        const searchValue = this.value.toLowerCase();
        const rows = document.querySelectorAll("tbody tr");

        rows.forEach(row => {
            const rowText = row.textContent.toLowerCase();

            row.style.display = rowText.includes(searchValue)
                ? ""
                : "none";
        });

    });
}

//-------Transaction Search-------//
const transactionSearch = document.getElementById("transactionSearch");

if (transactionSearch) {
    transactionSearch.addEventListener("input", function () {

        const searchValue = this.value.toLowerCase();
        const rows = document.querySelectorAll("tbody tr");

        rows.forEach(row => {
            const rowText = row.textContent.toLowerCase();

            row.style.display = rowText.includes(searchValue)
                ? ""
                : "none";
        });

    });
}


// Load Accounts from Backend
const accountsTableBody = document.getElementById("accountsTableBody");

if (accountsTableBody) {

    fetch("http://localhost:8080/api/accounts")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load accounts");
            }
            return response.json();
        })
        .then(accounts => {

            accountsTableBody.innerHTML = "";

            accounts.forEach(account => {

                const row = document.createElement("tr");

                row.innerHTML = `
                    <td>${account.accountNumber}</td>
                    <td>${account.customer.name}</td>
                    <td>${account.accountType}</td>
                    <td>₹${account.balance}</td>
                    <td>Active</td>
                    <td>
                        <button onclick="deleteAccount(${account.accountNumber})">
                            Delete
                        </button>
                    </td>
                `;

                accountsTableBody.appendChild(row);
            });

        })
        .catch(error => {
            console.error("Error:", error);
            accountsTableBody.innerHTML =
                "<tr><td colspan='5'>Unable to load accounts.</td></tr>";
        });
}

// Load Transactions from Backend
const transactionsTableBody = document.getElementById("transactionsTableBody");

if (transactionsTableBody) {

    fetch("http://localhost:8080/api/transactions")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load transactions");
            }
            return response.json();
        })
        .then(transactions => {

            transactionsTableBody.innerHTML = "";

            transactions.forEach(transaction => {

                const row = document.createElement("tr");

                row.innerHTML = `
                    <td>${transaction.transactionId}</td>
                    <td>${transaction.accountNumber}</td>
                    <td>${transaction.transactionType}</td>
                    <td>₹${transaction.amount}</td>
                    <td>${transaction.date}</td>
                    <td>${transaction.time}</td>
                `;

                transactionsTableBody.appendChild(row);
            });

        })
        .catch(error => {
            console.error("Error:", error);
            transactionsTableBody.innerHTML =
                "<tr><td colspan='5'>Unable to load transactions.</td></tr>";
        });
}

// Load Customers from Backend
const customersTableBody = document.getElementById("customersTableBody");

if (customersTableBody) {

    fetch("http://localhost:8080/api/customers")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load customers");
            }
            return response.json();
        })
        .then(customers => {

            customersTableBody.innerHTML = "";

            customers.forEach(customer => {

                const row = document.createElement("tr");

                row.innerHTML = `
                    <td>${customer.customerId}</td>
                    <td>${customer.name}</td>
                    <td>${customer.age}</td>
                    <td>${customer.phoneNumber}</td>
                    <td>${customer.email}</td>
                `;

                customersTableBody.appendChild(row);
            });

        })
        .catch(error => {
            console.error("Error:", error);
            customersTableBody.innerHTML =
                "<tr><td colspan='5'>Unable to load customers.</td></tr>";
        });
}

// Load Dashboard Statistics
const totalAccounts = document.getElementById("totalAccounts");

if (totalAccounts) {

    fetch("http://localhost:8080/api/dashboard/stats")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load customers");
            }
            return response.json();
        })

        .then(data => {

            // Total Accounts
            document.getElementById("totalAccounts").textContent =
                data.totalAccounts;

            // Total Customers
            document.getElementById("totalCustomers").textContent =
                data.totalCustomers;

            // Total Balance

            document.getElementById("totalBalance").textContent =
                "₹" + data.totalBalance.toLocaleString("en-IN");

        })
        .catch(error => {
            console.error("Dashboard Error:", error);
        });
}


// Recent Transaction in dashboard
const recentTransactionsBody = document.getElementById("recentTransactionsBody");

if (recentTransactionsBody) {
    fetch("http://localhost:8080/api/transactions")
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load transactions");
            }
            return response.json();
        })
        .then(transactions => {
            recentTransactionsBody.innerHTML = "";

            // Show only the latest 5 transactions
            const recentTransactions = transactions.slice(-5).reverse();

            recentTransactions.forEach(transaction => {
                const row = document.createElement("tr");

                row.innerHTML = `
                    <td>${transaction.transactionId}</td>
                    <td>${transaction.accountNumber}</td>
                    <td>${transaction.transactionType}</td>
                    <td>₹${transaction.amount}</td>
                    <td>${transaction.date}</td>
                `;

                recentTransactionsBody.appendChild(row);
            });

            if (recentTransactions.length === 0) {
                recentTransactionsBody.innerHTML =
                    "<tr><td colspan='5'>No transactions found.</td></tr>";
            }
        })
        .catch(error => {
            console.error("Dashboard Transactions Error:", error);
            recentTransactionsBody.innerHTML =
                "<tr><td colspan='5'>Unable to load transactions.</td></tr>";
        });
}

// Delete Account
function deleteAccount(accountNumber) {
    const confirmDelete = confirm(
        "Are you sure you want to delete this account?"
    );

    if (!confirmDelete) return;

    fetch(`http://localhost:8080/api/accounts/${accountNumber}`, {
        method: "DELETE"
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to delete account");
        }

        alert("Account deleted successfully!");
        location.reload();
    })
    .catch(error => {
        console.error("Delete Error:", error);
        alert("Unable to delete account.");
    });
}