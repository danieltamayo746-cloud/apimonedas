package apimonedas.apimonedas.controladores;

import apimonedas.apimonedas.entidades.CambioMoneda;
import apimonedas.apimonedas.interfaces.ICambioMonedaServicio;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cambios")
@CrossOrigin(origins = "http://localhost:4200")
public class CambioMonedaControlador {

    private final ICambioMonedaServicio servicio;

    public CambioMonedaControlador(ICambioMonedaServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/listar")
    public List<CambioMoneda> listar() {
        return servicio.listar();
    }

    @GetMapping("/buscar/{id}")
    public CambioMoneda buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @PostMapping("/agregar")
    public CambioMoneda agregar(@RequestBody CambioMoneda cambio) {
        return servicio.agregar(cambio);
    }

    @PutMapping("/actualizar/{id}")
    public CambioMoneda actualizar(@PathVariable Long id, @RequestBody CambioMoneda cambio) {
        return servicio.actualizar(id, cambio);
    }

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
