const formulario = document.getElementById("formUsuario");

formulario.addEventListener("submit", function (e) {

    e.preventDefault();

    const usuario = {
        nombre: document.getElementById("nombre").value,
        correo: document.getElementById("correo").value,
        password: document.getElementById("password").value
    };

    fetch("http://localhost:8080/usuarios", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(usuario)

    })
    .then(response => response.json())
    .then(data => {

        console.log("Usuario guardado:", data);

        alert("Usuario registrado correctamente");

        formulario.reset();

    })
    .catch(error => {
        console.error(error);
    });

});


const formReserva = document.getElementById("formReserva");

formReserva.addEventListener("submit", function (e) {

    e.preventDefault();

    const reserva = {

        fecha: document.getElementById("fechaReserva").value,

        hora: document.getElementById("horaReserva").value,

        personas: document.getElementById("personasReserva").value,

        notas: document.getElementById("notasReserva").value

    };

    fetch("http://localhost:8080/reservas", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(reserva)

    })
    .then(response => response.json())
    .then(data => {

        alert("Reserva registrada correctamente");

        formReserva.reset();

        console.log(data);

    })
    .catch(error => {
        console.error(error);
    });

});