// async function save(){
//
//     const payload = {
//
//         type:
//         document.getElementById(
//             "type").value,
//
//         value:
//         document.getElementById(
//             "value").value,
//
//         status:
//         document.getElementById(
//             "status").value
//     };
//
//     await fetch(
//         "/api/access-control",
//         {
//             method:"POST",
//
//             headers:{
//                 "Content-Type":
//                     "application/json"
//             },
//
//             body:
//                 JSON.stringify(payload)
//         });
//
//     alert("Saved");
// }
//
// async function loadData(){
//
//     const response =
//         await fetch(
//             "/api/access-control");
//
//     const data =
//         await response.json();
//
//     document.getElementById(
//         "result").innerText =
//         JSON.stringify(
//             data,
//             null,
//             2);
// }

let allEntries = [];

async function save() {

    const payload = {

        type:
        document.getElementById("type").value,

        value:
        document.getElementById("value").value,

        status:
        document.getElementById("status").value
    };

    try {

        await fetch("/api/access-control", {

            method:"POST",

            headers:{
                "Content-Type":"application/json"
            },

            body:JSON.stringify(payload)
        });

        alert("Entry Saved");

        document.getElementById("value").value="";

        loadData();

    } catch(error){

        alert("Failed to Save");
    }
}

async function loadData(){

    const response =
    await fetch("/api/access-control");

    allEntries =
    await response.json();

    renderTable(allEntries);

    document.getElementById("totalEntries").innerText =
    allEntries.length;

    document.getElementById("whiteCount").innerText =
    allEntries.filter(
        e => e.status === "WHITELIST"
    ).length;

    document.getElementById("blackCount").innerText =
    allEntries.filter(
        e => e.status === "BLACKLIST"
    ).length;
}

function renderTable(data){

    let html = "";

    data.forEach(entry => {

        html += `
<tr>

<td>${entry.id}</td>

<td>${entry.type}</td>

<td>${entry.value}</td>

<td>
    ${
    entry.status === "WHITELIST"
        ?
        `<span class="badge-green">
                        WHITELIST
                    </span>`
        :
        `<span class="badge-red">
                        BLACKLIST
                    </span>`
}
</td>

</tr>
`;
    });

    document.getElementById("entriesBody").innerHTML =
    html;
}

function filterEntries(){

    const keyword =
    document.getElementById("searchBox")
    .value
    .toLowerCase();

    const filtered =
    allEntries.filter(entry =>

        entry.value.toLowerCase()
        .includes(keyword)

        ||

        entry.type.toLowerCase()
        .includes(keyword)
    );

    renderTable(filtered);
}

loadData();
