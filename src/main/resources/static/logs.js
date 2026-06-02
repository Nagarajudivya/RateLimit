async function loadLogs() {

    const response =
        await fetch("/api/logs");

    const logs =
        await response.json();

    let rows = "";

    logs.forEach(log => {

        rows += `
            <tr>
                <td>${log.id}</td>
                <td>${log.userId}</td>
                <td>${log.ipAddress}</td>
                <td>${log.algorithm}</td>
                <td>${log.status}</td>
                <td>${log.requestTime}</td>
            </tr>
        `;
    });

    document.getElementById(
        "logsTable").innerHTML =
        rows;
}