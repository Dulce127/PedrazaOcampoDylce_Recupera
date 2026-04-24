package com.recu.recuDelRecuXD.Repository;

import com.recu.recuDelRecuXD.Entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UsuarioRepository extends JpaRepository <UsuarioEntity, Long> {
}
