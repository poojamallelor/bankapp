function navigate(page) {
  window.location.href = page;
}
// app.js

const API_URL = "http://localhost:8080/api/accounts";

document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("createAccountForm");

  if (form) {
    form.addEventListener("submit", async (e) => {
      e.preventDefault();

      const account = {
        accountHolderName: document.getElementById("holderName").value,
        balance: parseFloat(document.getElementById("initialDeposit").value)
      };

      try {
        const response = await fetch("http://localhost:8080/api/accounts", {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify(account)
        });

        if (response.ok) {
          alert("✅ Account created successfully!");
          window.location.href = "list.html"; // redirect to list page
        } else {
          alert("❌ Failed to create account");
        }
      } catch (error) {
        console.error("Error:", error);
        alert("⚠️ Cannot reach backend! Is Spring Boot running?");
      }
    });
  }
});


// ---------------- DEPOSIT ----------------
async function deposit(event) {
    event.preventDefault();
    const id = document.getElementById("accountId").value;
    const amount = document.getElementById("amount").value;

    const response = await fetch(`${API_URL}/${id}/deposit?amount=${amount}`, {
        method: "PUT"
    });

    if (response.ok) {
        alert("Deposit successful!");
    } else {
        alert("Deposit failed!");
    }
}

// ---------------- WITHDRAW ----------------
async function withdraw(event) {
    event.preventDefault();
    const id = document.getElementById("accountId").value;
    const amount = document.getElementById("amount").value;

    const response = await fetch(`${API_URL}/${id}/withdraw?amount=${amount}`, {
        method: "PUT"
    });

    if (response.ok) {
        alert("Withdrawal successful!");
    } else {
        alert("Withdrawal failed!");
    }
}

// ---------------- DELETE ----------------
async function deleteAccount(event) {
    event.preventDefault();
    const id = document.getElementById("accountId").value;

    const response = await fetch(`${API_URL}/${id}`, {
        method: "DELETE"
    });

    if (response.ok) {
        alert("Account deleted successfully!");
    } else {
        alert("Error deleting account.");
    }
}

// ---------------- LIST ----------------
async function listAccounts() {
    const response = await fetch(API_URL);
    const accounts = await response.json();

    const table = document.getElementById("accountsTable");
    table.innerHTML = `
        <tr>
            <th>ID</th>
            <th>Holder Name</th>
            <th>Balance</th>
        </tr>
    `;

    accounts.forEach(acc => {
        table.innerHTML += `
            <tr>
                <td>${acc.id}</td>
                <td>${acc.accountHolderName}</td>
                <td>${acc.balance}</td>
            </tr>
        `;
    });
}


