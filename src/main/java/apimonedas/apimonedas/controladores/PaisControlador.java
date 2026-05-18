package apimonedas.apimonedas.controladores;

import apimonedas.apimonedas.entidades.Pais;
import apimonedas.apimonedas.interfaces.IPaisServicio;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paises")
@CrossOrigin(origins = "http://localhost:4200")
public class PaisControlador {

    private final IPaisServicio servicio;

    public PaisControlador(IPaisServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/listar")
    public List<Pais> listar() {
        return servicio.listar();
    }

    @GetMapping("/buscar/{id}")
    public Pais buscar(@PathVariable Long id) {
        return servicio.buscar(id);
    }

    @PostMapping("/agregar")
    public Pais agregar(@RequestBody Pais pais) {
        return servicio.agregar(pais);
    }

    @PutMapping("/actualizar/{id}")
    public Pais actualizar(@PathVariable Long id, @RequestBody Pais pais) {
        return servicio.actualizar(id, pais);
    }

    @DeleteMapping("/eliminar/{id}")
    public void eliminar(@PathVariable Long id) {
        servicio.eliminar(id);
    }
}
