package apimonedas.apimonedas.entidades;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "cambiomoneda")
public class CambioMoneda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "IdMoneda", referencedColumnName = "Id")
    private Moneda moneda;

    @Column(name = "Fecha")
    private LocalDate fecha;

    @Column(name = "Cambio")
    private Float valor;

    public CambioMoneda() {}

    public CambioMoneda(Long id, Moneda moneda, LocalDate fecha, Float valor) {
        this.id = id;
        this.moneda = moneda;
        this.fecha = fecha;
        this.valor = valor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Moneda getMoneda() { return moneda; }
    public void setMoneda(Moneda moneda) { this.moneda = moneda; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public Float getValor() { return valor; }
    public void setValor(Float valor) { this.valor = valor; }
}
