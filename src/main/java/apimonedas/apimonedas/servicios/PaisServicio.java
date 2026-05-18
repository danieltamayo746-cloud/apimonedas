package apimonedas.apimonedas.servicios;

import apimonedas.apimonedas.entidades.Pais;
import apimonedas.apimonedas.interfaces.IPaisServicio;
import apimonedas.apimonedas.repositorios.PaisRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaisServicio implements IPaisServicio {

    private final PaisRepositorio repositorio;

    public PaisServicio(PaisRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Pais> listar() {
        return repositorio.findAll();
    }

    @Override
    public Pais buscar(Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @Override
    public Pais agregar(Pais pais) {
        return repositorio.save(pais);
    }

    @Override
    public Pais actualizar(Long id, Pais pais) {
        var encontrado = repositorio.findById(id);
        if (encontrado.isPresent()) {
            var p = encontrado.get();
            p.setNombre(pais.getNombre());
            p.setCodigoAlfa2(pais.getCodigoAlfa2());
            p.setCodigoAlfa3(pais.getCodigoAlfa3());
            p.setMoneda(pais.getMoneda());
            p.setMapa(pais.getMapa());
            p.setBandera(pais.getBandera());
            return repositorio.save(p);
        }
        return null;
    }

    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
