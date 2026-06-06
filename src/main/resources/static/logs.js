// async function loadLogs() {
//
//     const response =
//         await fetch("/api/logs");
//
//     const logs =
//         await response.json();
//
//     let rows = "";
//
//     logs.forEach(log => {
//
//         rows += `
//             <tr>
//                 <td>${log.id}</td>
//                 <td>${log.userId}</td>
//                 <td>${log.ipAddress}</td>
//                 <td>${log.algorithm}</td>
//                 <td>${log.status}</td>
//                 <td>${log.requestTime}</td>
//             </tr>
//         `;
//     });
//
//     document.getElementById(
//         "logsTable").innerHTML =
//         rows;
// }

let allLogs = [];

async function loadLogs() {

    try {

        const response =
        await fetch("/api/logs");

        allLogs =
        await response.json();

        renderLogs(allLogs);

        updateStats(allLogs);

    } catch(error){

        console.error(error);
        alert("Failed to load logs");
    }
}

function renderLogs(logs){

    let rows = "";

    logs.forEach(log => {

        rows += `
<tr>

<td>${log.id}</td>

<td>${log.userId || '-'}</td>

<td>${log.ipAddress || '-'}</td>

<td>${log.algorithm || '-'}</td>

<td>
    ${
    log.status === "ALLOWED"
        ?
        `<span class="badge-green">
                        ALLOWED
                    </span>`
        :
        `<span class="badge-red">
                        BLOCKED
                    </span>`
}
</td>

<td>
    ${formatDate(log.requestTime)}
</td>

</tr>
`;
    });

    document.getElementById(
        "logsTable").innerHTML = rows;
}

function updateStats(logs){

    document.getElementById(
        "totalLogs").innerText =
        logs.length;

    document.getElementById(
        "allowedCount").innerText =
        logs.filter(
            log => log.status === "ALLOWED"
        ).length;

    document.getElementById(
        "blockedCount").innerText =
        logs.filter(
            log => log.status === "BLOCKED"
        ).length;
}

function filterLogs(){

    const keyword =
    document.getElementById(
        "searchInput")
        .value
        .toLowerCase();

    const filtered =
    allLogs.filter(log =>

        (log.userId || "")
        .toLowerCase()
        .includes(keyword)

        ||

        (log.ipAddress || "")
        .toLowerCase()
        .includes(keyword)

        ||

        (log.algorithm || "")
        .toLowerCase()
        .includes(keyword)

    );

    renderLogs(filtered);
}

function formatDate(dateString){

    if(!dateString)
        return "-";

    return new Date(dateString)
        .toLocaleString();
}

loadLogs();
