async function createRule() {

    const payload = {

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

    const response =
        await fetch(
            "/api/rules",
            {
                method:"POST",
                headers:{
                    "Content-Type":
                        "application/json"
                },
                body:
                    JSON.stringify(payload)
            });

    alert("Rule Created");
}

async function loadRules() {

    const response =
        await fetch("/api/rules");

    const data =
        await response.json();

    document.getElementById(
        "rules").innerText =
        JSON.stringify(
            data,
            null,
            2);
}

async function assignRule() {

    const payload = {

        userId:
        document.getElementById(
            "userId").value,

        ruleId:
            parseInt(
                document.getElementById(
                    "ruleId").value)
    };

    await fetch(
        "/api/dynamic-rules/assign",
        {
            method:"POST",
            headers:{
                "Content-Type":
                    "application/json"
            },
            body:
                JSON.stringify(payload)
        });

    alert("Rule Assigned");
}

async function searchRule() {

    const user =
        document.getElementById(
            "searchUser").value;

    const response =
        await fetch(
            "/api/dynamic-rules/" + user);

    const data =
        await response.json();

    document.getElementById(
        "result").innerText =
        JSON.stringify(
            data,
            null,
            2);
}