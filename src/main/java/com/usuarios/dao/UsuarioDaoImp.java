package com.usuarios.dao;

import com.usuarios.models.Usuario;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;



@Repository
@Transactional
public class UsuarioDaoImp implements UsuarioDao {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Usuario> obtenerUsuarios() {

        String query = "FROM Usuario";
        return entityManager.createQuery(query).getResultList();

    }

    @Override
    public void eliminar(Long id) {
        Usuario usuario=entityManager.find(Usuario.class, id);

        entityManager.remove(usuario);
    }

    @Override
    public void registrar(Usuario usuario) {

        entityManager.merge(usuario);

    }

    @Override
    public boolean verificarCredenciales(Usuario usuario) {

        String query = "FROM Usuario u WHERE u.email=:email";

        List<Usuario> listar=entityManager.createQuery(query).setParameter("email", usuario.getEmail()).getResultList();

        if(listar.isEmpty()) {
            return false;
        }
        String pass_hasheado= listar.get(0).getPassword();

        Argon2 argon2= Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);

        boolean passEsIgual= argon2.verify(pass_hasheado, usuario.getPassword());



        return passEsIgual;
    }

}
