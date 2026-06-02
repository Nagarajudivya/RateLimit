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
        "Allowed = "
        + result.allowed;

    document.getElementById(
        "blocked").innerText =
        "Blocked = "
        + result.blocked;
}