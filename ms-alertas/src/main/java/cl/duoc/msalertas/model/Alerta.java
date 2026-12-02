package cl.duoc.msalertas.model;

import jakarta.persistence.*;

@Entity
@Table(name = "alertas")
public class Alerta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long puntoId;

    private Long medicionId;

    @Column(nullable = false)
    private String tipo; // ADVERTENCIA, CRITICO

    @Column(nullable = false)
    private String estado = "ABIERTA"; // ABIERTA, CERRADA

    private String accionCorrectiva;
    private String responsableAccion;
    private String fechaCreacion;
    private String fechaCierre;

    public Alerta() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPuntoId() { return puntoId; }
    public void setPuntoId(Long puntoId) { this.puntoId = puntoId; }
    public Long getMedicionId() { return medicionId; }
    public void setMedicionId(Long medicionId) { this.medicionId = medicionId; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getAccionCorrectiva() { return accionCorrectiva; }
    public void setAccionCorrectiva(String accionCorrectiva) { this.accionCorrectiva = accionCorrectiva; }
    public String getResponsableAccion() { return responsableAccion; }
    public void setResponsableAccion(String responsableAccion) { this.responsableAccion = responsableAccion; }
    public String getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public String getFechaCierre() { return fechaCierre; }
    public void setFechaCierre(String fechaCierre) { this.fechaCierre = fechaCierre; }
}