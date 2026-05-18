package apimonedas.apimonedas.interfaces;

import apimonedas.apimonedas.entidades.CambioMoneda;
import apimonedas.apimonedas.entidades.FiltroPeriodo;
import java.util.List;

public interface ICambioMonedaServicio {
    List<CambioMoneda> listar();
    CambioMoneda buscar(Long id);
    CambioMoneda agregar(CambioMoneda cambio);
    CambioMoneda actualizar(Long id, CambioMoneda cambio);
    void eliminar(Long id);
    List<CambioMoneda> listarPorPeriodo(FiltroPeriodo filtro);
}
