package es.uah.acuario.escoparatodos.repository;


import es.uah.acuario.escoparatodos.model.Mensaje;
import es.uah.acuario.escoparatodos.model.MensajeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MensajeRepository extends JpaRepository<Mensaje, MensajeId> {
    List<Mensaje> findByIdUsuario(String usuario);
}

