package es.uah.acuario.escoparatodos.repository;

import es.uah.acuario.escoparatodos.model.PeticionGptHistorico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PeticionGptHistoricoRepository extends JpaRepository<PeticionGptHistorico, Long> {
    List<PeticionGptHistorico> findByUsuarioIdOrderByTimestampDesc(Long usuarioId);
}