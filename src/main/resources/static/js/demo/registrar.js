$(document).ready(function() {
    // IMPORTANTE: Quita la llamada a registrarUsuarios() aquí.
    // Esta función debe ejecutarse SOLO cuando el usuario hace clic en el botón.
    // La tenías llamándose inmediatamente al cargar la página, lo cual es incorrecto.

    // Si quieres que el código del formulario se ejecute, se debe llamar desde el HTML.
    // El HTML ya tiene: <a onclick="registrarUsuarios()" ...>
});

async function registrarUsuarios() {
    let datos = {};
    datos.nombre = document.getElementById("txtNombre").value;
    datos.apellido = document.getElementById("txtApellido").value;
    datos.email = document.getElementById("txtEmail").value;
    datos.telefono = document.getElementById("txtTelefono").value;
    datos.password = document.getElementById("txtPassword").value;

    let repetirPassword = document.getElementById("txtRepetirPassword").value;

    // 1. **VALIDACIÓN LOCAL (Contraseñas)**
    if (repetirPassword !== datos.password) {
        alert("Las contraseñas no coinciden. Por favor, verifícalas.");
        return; // Detiene la ejecución de la función si las contraseñas no coinciden.
    }

    try {
        // 2. **LLAMADA A LA API PARA REGISTRO**
        const request = await fetch('api/registrarUsuarios', {
            method: 'POST',
            headers: {
                'Accept': 'application/json',
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(datos)
        });

        // Verifica si la respuesta del servidor es exitosa (código 200-299)
        if (request.ok) {
            alert('Usuario Registrado Correctamente');
            // 3. **REDIRECCIÓN SÓLO SI EL REGISTRO FUE EXITOSO**
            window.location.href = 'login.html';
        } else {
            // Maneja errores de servidor (e.g., el email ya existe)
            const errorData = await request.json(); // Intenta leer el mensaje de error del servidor
            alert('Error al registrar usuario: ' + (errorData.message || request.statusText));
        }
    } catch (error) {
        // Maneja errores de conexión o red
        console.error("Error en la solicitud de registro:", error);
        alert('Hubo un problema de conexión al intentar registrar. Inténtalo de nuevo.');
    }
}