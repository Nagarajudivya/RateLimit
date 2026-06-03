async function createRule(){

    const payload = {

        endpoint:
        document.getElementById(
            "endpoint").value,

        limitCount:
            parseInt(
                document.getElementById(
                    "limitCount").value),

        windowSeconds:
            parseInt(
                document.getElementById(
                    "windowSeconds").value),

        algorithm:
        document.getElementById(
            "algorithm").value
    };

    await fetch(
        "/api/endpoint-rules",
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

async function loadRules(){

    const response =
        await fetch(
            "/api/endpoint-rules");

    const data =
        await response.json();

    document.getElementById(
        "result").innerText =

        JSON.stringify(
            data,
            null,
            2);
}