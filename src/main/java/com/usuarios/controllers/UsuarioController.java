package com.usuarios.controllers;

import com.usuarios.dao.UsuarioDao;
import com.usuarios.models.Usuario;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

@RestController
public class UsuarioController {

    @Autowired
    private UsuarioDao usuarioDao;

    @GetMapping("/prueba")
    public String prueba(){
        return "prueba";//esta linea nos devuelve un mensaje
    }

    @GetMapping("api/usuarios")
    public List<Usuario> GetUsuarios(){
        List<Usuario> usuarios = new ArrayList<>();//devuelve una lista de usuarios

        Usuario usuario = new Usuario();
        usuario.setId(1L);//"L" indica Long
        usuario.setNombre("Santi");
        usuario.setApellido("Gomez");
        usuario.setEmail("sgb2005@gmail.com");
        usuario.setTelefono("2616673849");
        usuario.setPassword("2005");

        Usuario usuario2 = new Usuario();
        usuario2.setId(2L);
        usuario2.setNombre("More");
        usuario2.setApellido("Delgado");
        usuario2.setEmail("DelMor2456@gmail.com");
        usuario2.setTelefono("26174858");
        usuario2.setPassword("12345");

        Usuario usuario3 = new Usuario();
        usuario2.setId(3L);
        usuario2.setNombre("More");
        usuario2.setApellido("Delgado");
        usuario2.setEmail("DelMor2456@gmail.com");
        usuario2.setTelefono("26174858");
        usuario2.setPassword("12345");

        usuarios.add(usuario);
        usuarios.add(usuario2);
        usuarios.add(usuario3);

        return usuarios;
    }

    @GetMapping("api/user")
    public List<Usuario> GetUsuarios2(){
        List<Usuario> user = usuarioDao.obtenerUsuarios();
        return user;
    }

    @DeleteMapping("api/usuarios/{id}")
    public void eliminar(@PathVariable Long id){

        usuarioDao.eliminar(id);
    }

    @PostMapping("api/registrarUsuarios")
    public void registrarUsuarios(@RequestBody Usuario usuario){
        Argon2 argon2;
        argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

        String pass_hasheado= argon2.hash(1, 1024, 1, usuario.getPassword());
        usuario.setPassword(pass_hasheado);


        usuarioDao.registrar(usuario);
    }

}
