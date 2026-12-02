package cl.duoc.mspuntos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "puntos_medicion")
public class PuntoMedicion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String granja;

    private String ubicacion;
    private Boolean activo = true;

    public PuntoMedicion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getGranja() { return granja; }
    public void setGranja(String granja) { this.granja = granja; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }
}