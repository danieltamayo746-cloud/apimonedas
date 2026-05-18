package apimonedas.apimonedas.controladores;

import apimonedas.apimonedas.entidades.CambioMoneda;
import apimonedas.apimonedas.entidades.FiltroPeriodo;
import apimonedas.apimonedas.entidades.Moneda;
import apimonedas.apimonedas.interfaces.ICambioMonedaServicio;
import apimonedas.apimonedas.interfaces.IMonedaServicio;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/monedas")
@CrossOrigin(origins = "http://localhost:4200")
public class MonedaControlador {

    private final IMonedaServicio servicio;
    private final ICambioMonedaServicio cambioServicio;

    public MonedaControlador(IMonedaServicio servicio, ICambioMonedaServicio cambioServicio) {
        this.servicio = servicio;
        this.cambioServicio = cambioServicio;
    }

    @GetMapping("/listar")
    public List<Moneda> listar() {
        return servicio.listar();
    }

    @GetMapping("/buscar/{id}")
    public Moneda buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @PostMapping("/agregar")
    public Moneda agregar(@RequestBody Moneda moneda) {
        return servicio.agregar(moneda);
    }

    @PutMapping("/actualizar/{id}")
    public Moneda actualizar(@PathVariable Long id, @RequestBody Moneda moneda) {
        return servicio.actualizar(id, moneda);
    }

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }

    @GetMapping("/listarporperiodo")
    public List<CambioMoneda> listarPorPeriodo(@RequestBody FiltroPeriodo filtro) {
        return cambioServicio.listarPorPeriodo(filtro);
    }
}
