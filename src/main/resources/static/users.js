// async function saveUser() {
//
//     const user = {
//
//         username:
//         document.getElementById(
//             "username").value,
//
//         email:
//         document.getElementById(
//             "email").value,
//
//         ruleId:
//             parseInt(
//                 document.getElementById(
//                     "ruleId").value)
//     };
//
//     await fetch("/api/users", {
//
//         method:"POST",
//
//         headers:{
//             "Content-Type":
//                 "application/json"
//         },
//
//         body:
//             JSON.stringify(user)
//     });
//
//     loadUsers();
// }
//
// async function loadUsers() {
//
//     const response =
//         await fetch("/api/users");
//
//     const users =
//         await response.json();
//
//     let html = "";
//
//     users.forEach(user => {
//
//         html += `
//         <tr>
//             <td>${user.id}</td>
//             <td>${user.username}</td>
//             <td>${user.email}</td>
//             <td>${user.rule.ruleName}</td>
//         </tr>`;
//     });
//
//     document.getElementById(
//         "usersBody").innerHTML =
//         html;
// }
//
// loadUsers();



let allUsers = [];

async function saveUser() {

    const user = {

        username:
        document.getElementById("username").value,

        email:
        document.getElementById("email").value,

        ruleId:
        parseInt(document.getElementById("ruleId").value)
    };

    try {

        await fetch("/api/users", {

            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body:JSON.stringify(user)
        });

        loadUsers();

        document.getElementById("username").value="";
        document.getElementById("email").value="";
        document.getElementById("ruleId").value="";

    } catch(error){

        alert("Failed to save user");
    }
}

async function loadUsers(){

    const response =
    await fetch("/api/users");

    allUsers =
    await response.json();

    renderUsers(allUsers);

    document.getElementById("userCount").innerText =
    allUsers.length;
}

function renderUsers(users){

    let html="";

    users.forEach(user=>{

        html += `
<tr>

<td>${user.id}</td>

<td>
    <div class="user-info">

        <div class="avatar">
            ${user.username.charAt(0).toUpperCase()}
        </div>

        ${user.username}

    </div>
</td>

<td>${user.email}</td>

<td>
                <span class="badge">
                    ${user.rule?.ruleName || 'No Rule'}
                </span>
</td>

</tr>`;
    });

    document.getElementById("usersBody").innerHTML =
    html;
}

function filterUsers(){

    const keyword =
    document.getElementById("searchInput")
    .value
    .toLowerCase();

    const filtered =
    allUsers.filter(user =>

        user.username.toLowerCase().includes(keyword)
        ||
        user.email.toLowerCase().includes(keyword)
    );

    renderUsers(filtered);
}

loadUsers();
