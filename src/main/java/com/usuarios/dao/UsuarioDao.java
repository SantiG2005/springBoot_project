package com.usuarios.dao;

import com.usuarios.models.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Transactional
public interface UsuarioDao {
    List<Usuario> obtenerUsuarios();

    void eliminar(Long id);

    void registrar(Usuario usuario);

    boolean verificarCredenciales(@RequestBody Usuario usuario);

}
