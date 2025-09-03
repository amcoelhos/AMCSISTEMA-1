package br.com.amcoelhos.amcsistema.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.amcoelhos.amcsistema.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

}
