async function save(){

    const payload = {

        type:
        document.getElementById(
            "type").value,

        value:
        document.getElementById(
            "value").value,

        status:
        document.getElementById(
            "status").value
    };

    await fetch(
        "/api/access-control",
        {
            method:"POST",

            headers:{
                "Content-Type":
                    "application/json"
            },

            body:
                JSON.stringify(payload)
        });

    alert("Saved");
}

async function loadData(){

    const response =
        await fetch(
            "/api/access-control");

    const data =
        await response.json();

    document.getElementById(
        "result").innerText =
        JSON.stringify(
            data,
            null,
            2);
}