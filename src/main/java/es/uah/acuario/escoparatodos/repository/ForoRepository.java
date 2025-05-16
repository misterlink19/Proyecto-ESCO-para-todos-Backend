package es.uah.acuario.escoparatodos.repository;

import es.uah.acuario.escoparatodos.model.Foro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ForoRepository extends JpaRepository<Foro, Long> {

    @Query("SELECT f FROM Foro f LEFT JOIN FETCH f.suscriptores WHERE f.id = :id")
    Optional<Foro> findByIdWithSuscriptores(@Param("id") Long id);


}