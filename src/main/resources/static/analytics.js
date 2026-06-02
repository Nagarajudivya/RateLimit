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