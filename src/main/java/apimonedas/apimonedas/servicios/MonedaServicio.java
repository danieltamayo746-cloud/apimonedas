package apimonedas.apimonedas.servicios;

import apimonedas.apimonedas.entidades.Moneda;
import apimonedas.apimonedas.interfaces.IMonedaServicio;
import apimonedas.apimonedas.repositorios.MonedaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MonedaServicio implements IMonedaServicio {

    private final MonedaRepositorio repositorio;

    public MonedaServicio(MonedaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Moneda> listar() {
        return repositorio.findAll();
    }

    @Override
    public Moneda buscar(Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @Override
    public Moneda agregar(Moneda moneda) {
        return repositorio.save(moneda);
    }

    @Override
    public Moneda actualizar(Long id, Moneda moneda) {
        var encontrada = repositorio.findById(id);
        if (encontrada.isPresent()) {
            var m = encontrada.get();
            m.setNombre(moneda.getNombre());
            m.setSigla(moneda.getSigla());
            m.setSimbolo(moneda.getSimbolo());
            m.setEmisor(moneda.getEmisor());
            m.setImagen(moneda.getImagen());
            return repositorio.save(m);
        }
        return null;
    }

    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
