// Call the dataTables jQuery plugin
$(document).ready(function() {
    // Inicializa la tabla de datos
    $('#usuarios').DataTable();

    // Carga los usuarios al cargar la página
    cargarUsuarios();
});

async function cargarUsuarios() {
    // Realiza la petición a la API para obtener los usuarios
    const request = await fetch('api/user', {
        method: 'GET',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        }
    });

    // Convierte la respuesta a formato JSON
    const usuarios = await request.json();

    let listadoHTML = '';

    // Itera sobre cada usuario para crear una fila en la tabla
    for (let usuario of usuarios) {
        // Crea el botón de eliminar
        let botonEliminar = `<a href="#" onclick="eliminarUsuario(${usuario.id})" class="btn btn-danger btn-circle btn-sm">
                                <i class="fas fa-trash"></i>
                             </a>`;

        // Crea la fila completa de la tabla para el usuario actual
        let usuarioHTML = `<tr>
                             <td>${usuario.id}</td>
                             <td>${usuario.nombre} ${usuario.apellido}</td>
                             <td>${usuario.email}</td>
                             <td>${usuario.telefono}</td>
                             <td>${botonEliminar}</td>
                           </tr>`;

        // Agrega la fila a la lista HTML
        listadoHTML += usuarioHTML;
    }

    // Inserta todas las filas en el cuerpo de la tabla
    document.querySelector('#usuarios tbody').innerHTML = listadoHTML;
}

async function eliminarUsuario(id) {
    //alert(id);

    if (confirm('Desea eliminar el usuario?')) {

    }

    const request = await fetch('api/usuarios/' + id, {
        method: 'DELETE',
        headers: {
            'Accept': 'application/json',
            'Content-Type': 'application/json'
        }
    });
    location.reload()
}