// async function simulate() {
//
//     const body = {
//
//         totalRequests:
//             parseInt(
//                 document.getElementById(
//                     "requests").value),
//
//         bucketCapacity:
//             parseInt(
//                 document.getElementById(
//                     "capacity").value),
//
//         refillRate:
//             parseInt(
//                 document.getElementById(
//                     "refillRate").value)
//     };
//
//     const response =
//         await fetch(
//             "/api/simulate",
//             {
//                 method:"POST",
//
//                 headers:{
//                     "Content-Type":
//                         "application/json"
//                 },
//
//                 body:
//                     JSON.stringify(body)
//             });
//
//     const result =
//         await response.json();
//
//     document.getElementById(
//         "allowed").innerText =
//         "Allowed = "
//         + result.allowed;
//
//     document.getElementById(
//         "blocked").innerText =
//         "Blocked = "
//         + result.blocked;
// }


async function simulate() {

    const body = {

        totalRequests:
        parseInt(
            document.getElementById(
                "requests").value),

        bucketCapacity:
        parseInt(
            document.getElementById(
                "capacity").value),

        refillRate:
        parseInt(
            document.getElementById(
                "refillRate").value)
    };

    try {

        const response =
        await fetch(
            "/api/simulate",
            {
                method:"POST",

                headers:{
                    "Content-Type":
                    "application/json"
                },

                body:
                JSON.stringify(body)
            });

        const result =
        await response.json();

        document.getElementById(
            "allowed").innerText =
            result.allowed;

        document.getElementById(
            "blocked").innerText =
            result.blocked;

        const total =
        result.allowed +
        result.blocked;

        const successRate =
        ((result.allowed / total) * 100)
        .toFixed(1);

        document.getElementById(
            "successRate").innerText =
            successRate + "%";

        document.getElementById(
            "progressBar").style.width =
            successRate + "%";

        document.getElementById(
            "resultBox").innerHTML =

            `
<strong>Simulation Completed</strong>
<br><br>

    Total Requests :
    ${total}

    <br>

        Allowed :
        ${result.allowed}

        <br>

            Blocked :
            ${result.blocked}

            <br>

                Success Rate :
                ${successRate}%
                `;

                } catch(error){

                alert(
                    "Simulation Failed"
                );

                console.error(error);
            }
                }
