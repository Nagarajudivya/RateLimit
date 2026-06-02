async function loadUsers(){

    const response =
        await fetch(
            "/api/analytics/top-users");

    const data =
        await response.json();

    let rows="";

    data.forEach(item=>{

        rows += `
        <tr>
            <td>${item[0]}</td>
            <td>${item[1]}</td>
        </tr>`;
    });

    document.getElementById(
        "results").innerHTML = rows;
}

async function loadIps(){

    const response =
        await fetch(
            "/api/analytics/top-ips");

    const data =
        await response.json();

    let rows="";

    data.forEach(item=>{

        rows += `
        <tr>
            <td>${item[0]}</td>
            <td>${item[1]}</td>
        </tr>`;
    });

    document.getElementById(
        "results").innerHTML = rows;
}

async function loadAlgorithms(){

    const response =
        await fetch(
            "/api/analytics/algorithms");

    const data =
        await response.json();

    let rows="";

    data.forEach(item=>{

        rows += `
        <tr>
            <td>${item[0]}</td>
            <td>${item[1]}</td>
        </tr>`;
    });

    document.getElementById(
        "results").innerHTML = rows;
}