package br.com.starttech.cadastro_usuarios.cadastro_usuarios.repository;


import br.com.starttech.cadastro_usuarios.cadastro_usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
