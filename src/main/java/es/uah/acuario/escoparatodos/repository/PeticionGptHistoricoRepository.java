package es.uah.acuario.escoparatodos.repository;

import es.uah.acuario.escoparatodos.model.PeticionGptHistorico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface PeticionGptHistoricoRepository extends JpaRepository<PeticionGptHistorico, Long> {
    List<PeticionGptHistorico> findByUsuarioIdOrderByTimestampDesc(Long usuarioId);

    @Query("SELECT DATE(p.timestamp), COUNT(p) FROM PeticionGptHistorico p WHERE p.timestamp >= :fecha GROUP BY DATE(p.timestamp)")
    List<Object[]> getBusquedasPorDia(@Param("fecha") LocalDateTime fecha);

    @Query("SELECT p.input FROM PeticionGptHistorico p")
    List<String> findAllTerminos();
}