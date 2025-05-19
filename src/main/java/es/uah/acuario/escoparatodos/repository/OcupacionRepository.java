package es.uah.acuario.escoparatodos.repository;

import es.uah.acuario.escoparatodos.model.Ocupacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OcupacionRepository extends JpaRepository<Ocupacion, String> {
}
