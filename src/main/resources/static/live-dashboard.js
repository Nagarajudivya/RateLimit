async function loadAnalytics(){

    const response =
        await fetch(
            "/api/analytics"
        );

    const data =
        await response.json();

    document.getElementById(
        "total").innerText =
        data.totalRequests;

    document.getElementById(
        "allowed").innerText =
        data.allowedRequests;

    document.getElementById(
        "blocked").innerText =
        data.blockedRequests;
}

async function loadRecent(){

    const response =
        await fetch(
            "/api/analytics/recent"
        );

    const data =
        await response.json();

    let rows = "";

    data.forEach(request => {

        rows += `

        <tr>

        <td>${request.id}</td>

        <td>${request.userId}</td>

        <td>${request.ipAddress}</td>

        <td>${request.algorithm}</td>

        <td>${request.status}</td>

        <td>${request.requestTime}</td>

        </tr>

        `;
    });

    document.getElementById(
        "requestTable"
    ).innerHTML = rows;
}

function refreshDashboard(){

    loadAnalytics();

    loadRecent();
}

refreshDashboard();

setInterval(
    refreshDashboard,
    3000
);