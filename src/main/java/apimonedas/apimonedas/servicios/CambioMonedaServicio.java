package apimonedas.apimonedas.servicios;

import apimonedas.apimonedas.entidades.CambioMoneda;
import apimonedas.apimonedas.entidades.FiltroPeriodo;
import apimonedas.apimonedas.interfaces.ICambioMonedaServicio;
import apimonedas.apimonedas.repositorios.CambioMonedaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CambioMonedaServicio implements ICambioMonedaServicio {

    private final CambioMonedaRepositorio repositorio;

    public CambioMonedaServicio(CambioMonedaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<CambioMoneda> listar() {
        return repositorio.findAll();
    }

    @Override
    public CambioMoneda buscar(Long id) {
        return repositorio.findById(id).orElse(null);
    }

    @Override
    public CambioMoneda agregar(CambioMoneda cambio) {
        return repositorio.save(cambio);
    }

    @Override
    public CambioMoneda actualizar(Long id, CambioMoneda cambio) {
        var encontrado = repositorio.findById(id);
        if (encontrado.isPresent()) {
            var c = encontrado.get();
            c.setMoneda(cambio.getMoneda());
            c.setFecha(cambio.getFecha());
            c.setValor(cambio.getValor());
            return repositorio.save(c);
        }
        return null;
    }

    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }

    @Override
    public List<CambioMoneda> listarPorPeriodo(FiltroPeriodo filtro) {
        return repositorio.buscarPorPeriodoYSigla(
            filtro.getSigla(),
            filtro.getDesde(),
            filtro.getHasta()
        );
    }
}
