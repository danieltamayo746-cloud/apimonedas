package apimonedas.apimonedas.interfaces;

import apimonedas.apimonedas.entidades.Moneda;
import java.util.List;

public interface IMonedaServicio {
    List<Moneda> listar();
    Moneda buscar(Long id);
    Moneda agregar(Moneda moneda);
    Moneda actualizar(Long id, Moneda moneda);
    void eliminar(Long id);
}
