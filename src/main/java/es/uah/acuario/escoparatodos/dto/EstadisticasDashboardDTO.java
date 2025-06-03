package es.uah.acuario.escoparatodos.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;


@Schema(description = "Estadísticas del dashboard de la plataforma")
public class EstadisticasDashboardDTO {

    @Schema(description = "Total de usuarios registrados")
    public long totalUsuarios;

    @Schema(description = "Cantidad de usuarios activos")
    public long usuariosActivos;

    @Schema(description = "Porcentaje de usuarios activos sobre el total")
    public double porcentajeActivos;

    @Schema(description = "Cantidad de administradores")
    public long administradores;

    @Schema(description = "Top 10 términos más buscados")
    public List<TerminoBusquedaDTO> topBusquedas;

    @Schema(description = "Búsquedas realizadas por día (últimos 12 días)")
    public List<DatoDiarioDTO> busquedasPorDia;

    @Schema(description = "Usuarios registrados por día (últimos 12 días)")
    public List<DatoDiarioDTO> usuariosPorDia;

    public EstadisticasDashboardDTO() {}
    public EstadisticasDashboardDTO(long administradores, List<DatoDiarioDTO> busquedasPorDia, double porcentajeActivos, List<TerminoBusquedaDTO> topBusquedas, long totalUsuarios, long usuariosActivos, List<DatoDiarioDTO> usuariosPorDia) {
        this.administradores = administradores;
        this.busquedasPorDia = busquedasPorDia;
        this.porcentajeActivos = porcentajeActivos;
        this.topBusquedas = topBusquedas;
        this.totalUsuarios = totalUsuarios;
        this.usuariosActivos = usuariosActivos;
        this.usuariosPorDia = usuariosPorDia;
    }

    public long getAdministradores() {
        return administradores;
    }

    public void setAdministradores(long administradores) {
        this.administradores = administradores;
    }

    public List<DatoDiarioDTO> getBusquedasPorDia() {
        return busquedasPorDia;
    }

    public void setBusquedasPorDia(List<DatoDiarioDTO> busquedasPorDia) {
        this.busquedasPorDia = busquedasPorDia;
    }

    public double getPorcentajeActivos() {
        return porcentajeActivos;
    }

    public void setPorcentajeActivos(double porcentajeActivos) {
        this.porcentajeActivos = porcentajeActivos;
    }

    public List<TerminoBusquedaDTO> getTopBusquedas() {
        return topBusquedas;
    }

    public void setTopBusquedas(List<TerminoBusquedaDTO> topBusquedas) {
        this.topBusquedas = topBusquedas;
    }

    public long getTotalUsuarios() {
        return totalUsuarios;
    }

    public void setTotalUsuarios(long totalUsuarios) {
        this.totalUsuarios = totalUsuarios;
    }

    public long getUsuariosActivos() {
        return usuariosActivos;
    }

    public void setUsuariosActivos(long usuariosActivos) {
        this.usuariosActivos = usuariosActivos;
    }

    public List<DatoDiarioDTO> getUsuariosPorDia() {
        return usuariosPorDia;
    }

    public void setUsuariosPorDia(List<DatoDiarioDTO> usuariosPorDia) {
        this.usuariosPorDia = usuariosPorDia;
    }
}
