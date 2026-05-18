package apimonedas.apimonedas.interfaces;

import apimonedas.apimonedas.entidades.Pais;
import java.util.List;

public interface IPaisServicio {
    List<Pais> listar();
    Pais buscar(Long id);
    Pais agregar(Pais pais);
    Pais actualizar(Long id, Pais pais);
    void eliminar(Long id);
}
