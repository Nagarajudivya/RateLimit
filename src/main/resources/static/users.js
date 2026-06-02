async function saveUser() {

    const user = {

        username:
        document.getElementById(
            "username").value,

        email:
        document.getElementById(
            "email").value,

        ruleId:
            parseInt(
                document.getElementById(
                    "ruleId").value)
    };

    await fetch("/api/users", {

        method:"POST",

        headers:{
            "Content-Type":
                "application/json"
        },

        body:
            JSON.stringify(user)
    });

    loadUsers();
}

async function loadUsers() {

    const response =
        await fetch("/api/users");

    const users =
        await response.json();

    let html = "";

    users.forEach(user => {

        html += `
        <tr>
            <td>${user.id}</td>
            <td>${user.username}</td>
            <td>${user.email}</td>
            <td>${user.rule.ruleName}</td>
        </tr>`;
    });

    document.getElementById(
        "usersBody").innerHTML =
        html;
}

loadUsers();