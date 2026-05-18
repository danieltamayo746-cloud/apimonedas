package apimonedas.apimonedas.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "pais")
public class Pais {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @Column(name = "Pais", length = 50)
    private String nombre;

    @Column(name = "CodigoAlfa2", length = 5)
    private String codigoAlfa2;

    @Column(name = "CodigoAlfa3", length = 5)
    private String codigoAlfa3;

    @ManyToOne
    @JoinColumn(name = "IdMoneda", referencedColumnName = "Id")
    private Moneda moneda;

    @Column(name = "Mapa")
    private byte[] mapa;

    @Column(name = "Bandera")
    private byte[] bandera;

    public Pais() {}

    public Pais(Long id, String nombre, String codigoAlfa2, String codigoAlfa3, Moneda moneda) {
        this.id = id;
        this.nombre = nombre;
        this.codigoAlfa2 = codigoAlfa2;
        this.codigoAlfa3 = codigoAlfa3;
        this.moneda = moneda;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigoAlfa2() { return codigoAlfa2; }
    public void setCodigoAlfa2(String codigoAlfa2) { this.codigoAlfa2 = codigoAlfa2; }

    public String getCodigoAlfa3() { return codigoAlfa3; }
    public void setCodigoAlfa3(String codigoAlfa3) { this.codigoAlfa3 = codigoAlfa3; }

    public Moneda getMoneda() { return moneda; }
    public void setMoneda(Moneda moneda) { this.moneda = moneda; }

    public byte[] getMapa() { return mapa; }
    public void setMapa(byte[] mapa) { this.mapa = mapa; }

    public byte[] getBandera() { return bandera; }
    public void setBandera(byte[] bandera) { this.bandera = bandera; }
}
