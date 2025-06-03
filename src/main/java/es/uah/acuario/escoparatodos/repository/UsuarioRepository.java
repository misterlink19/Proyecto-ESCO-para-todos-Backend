package es.uah.acuario.escoparatodos.repository;

import es.uah.acuario.escoparatodos.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByEmail(String email);
    long countByRol(String rol);

    @Query("SELECT DATE(u.fechaDeRegistro), COUNT(u) FROM Usuario u WHERE u.fechaDeRegistro >= :fecha GROUP BY DATE(u.fechaDeRegistro)")
    List<Object[]> getUsuariosPorDia(@Param("fecha") LocalDateTime fecha);


    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.ultimoAcceso >= :desde")
    long countUsuariosActivosRecientes(@Param("desde") LocalDateTime desde);

}
