package es.uah.acuario.escoparatodos.repository;

import es.uah.acuario.escoparatodos.model.Foro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ForoRepository extends JpaRepository<Foro, Long> {
}