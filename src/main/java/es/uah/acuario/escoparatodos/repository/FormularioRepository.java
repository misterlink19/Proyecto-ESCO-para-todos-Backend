package es.uah.acuario.escoparatodos.repository;

import es.uah.acuario.escoparatodos.model.Formulario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FormularioRepository extends JpaRepository<Formulario, Long> {
}