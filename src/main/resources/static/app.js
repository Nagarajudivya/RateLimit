// async function saveRule() {
//
//     const ruleName =
//         document.getElementById(
//             "ruleName").value;
//
//     const response =
//         await fetch("/api/rules", {
//
//             method: "POST",
//
//             headers: {
//                 "Content-Type":
//                     "application/json"
//             },
//
//             body: JSON.stringify({
//                 ruleName: ruleName
//             })
//         });
//
//     const data =
//         await response.json();
//
//     console.log(data);
//
//     loadRules();
// }


async function saveRule() {

    const rule = {

        ruleName:
        document.getElementById(
            "ruleName").value,

        algorithm:
        document.getElementById(
            "algorithm").value,

        limitCount:
            parseInt(
                document.getElementById(
                    "limitCount").value),

        windowSeconds:
            parseInt(
                document.getElementById(
                    "windowSeconds").value)
    };

    await fetch("/api/rules", {

        method: "POST",

        headers: {
            "Content-Type":
                "application/json"
        },

        body: JSON.stringify(rule)
    });

    loadRules();
}

async function loadRules() {

    const response =
        await fetch("/api/rules");

    const rules =
        await response.json();

    let html = "";

    rules.forEach(rule => {

        html += `
            <li>
                ${rule.ruleName}
            </li>
        `;
    });


    document.getElementById(
        "ruleList").innerHTML = html;
}

loadRules();