// async function createRule(){
//
//     const payload = {
//
//         endpoint:
//         document.getElementById(
//             "endpoint").value,
//
//         limitCount:
//             parseInt(
//                 document.getElementById(
//                     "limitCount").value),
//
//         windowSeconds:
//             parseInt(
//                 document.getElementById(
//                     "windowSeconds").value),
//
//         algorithm:
//         document.getElementById(
//             "algorithm").value
//     };
//
//     await fetch(
//         "/api/endpoint-rules",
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
//     alert("Rule Created");
// }
//
// async function loadRules(){
//
//     const response =
//         await fetch(
//             "/api/endpoint-rules");
//
//     const data =
//         await response.json();
//
//     document.getElementById(
//         "result").innerText =
//
//         JSON.stringify(
//             data,
//             null,
//             2);
// }


const API_URL = "/api/endpoint-rules";

async function createRule() {

    const payload = {
        endpoint: document.getElementById("endpoint").value,
        limitCount: parseInt(document.getElementById("limitCount").value),
        windowSeconds: parseInt(document.getElementById("windowSeconds").value),
        algorithm: document.getElementById("algorithm").value
    };

    try {

        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payload)
        });

        if (!response.ok) {
            throw new Error("Failed to create rule");
        }

        alert("Rule Created Successfully");

        document.getElementById("endpoint").value = "";
        document.getElementById("limitCount").value = "";
        document.getElementById("windowSeconds").value = "";

        loadRules();

    } catch (error) {

        console.error(error);
        alert("Error Creating Rule");
    }
}

async function loadRules() {

    try {

        const response = await fetch(API_URL);

        const data = await response.json();

        const table = document.getElementById("rulesTable");

        if (!data.length) {

            table.innerHTML = `
                <tr>
                    <td colspan="5" class="loading">
                        No Rules Found
                    </td>
                </tr>
            `;
            return;
        }

        table.innerHTML = data.map(rule => `
            <tr>
                <td>${rule.id ?? "-"}</td>
                <td>${rule.endpoint}</td>
                <td>${rule.limitCount}</td>
                <td>${rule.windowSeconds}s</td>
                <td>
                    <span class="badge">
                        ${rule.algorithm}
                    </span>
                </td>
            </tr>
        `).join("");

    } catch (error) {

        console.error(error);

        document.getElementById("rulesTable").innerHTML = `
            <tr>
                <td colspan="5" class="loading">
                    Failed to Load Rules
                </td>
            </tr>
        `;
    }
}

window.onload = loadRules;