package cl.duoc.msmediciones.model;

import jakarta.persistence.*;

@Entity
@Table(name = "mediciones")
public class Medicion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long puntoId;

    @Column(nullable = false)
    private Double ppm;

    @Column(nullable = false)
    private String estado; // NORMAL, ADVERTENCIA, CRITICO

    private Double latitud;
    private Double longitud;
    private String fechaHora;
    private String usuarioCorreo;

    public Medicion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getPuntoId() { return puntoId; }
    public void setPuntoId(Long puntoId) { this.puntoId = puntoId; }
    public Double getPpm() { return ppm; }
    public void setPpm(Double ppm) { this.ppm = ppm; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Double getLatitud() { return latitud; }
    public void setLatitud(Double latitud) { this.latitud = latitud; }
    public Double getLongitud() { return longitud; }
    public void setLongitud(Double longitud) { this.longitud = longitud; }
    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }
    public String getUsuarioCorreo() { return usuarioCorreo; }
    public void setUsuarioCorreo(String usuarioCorreo) { this.usuarioCorreo = usuarioCorreo; }
}