package apimonedas.apimonedas.repositorios;

import apimonedas.apimonedas.entidades.Moneda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonedaRepositorio extends JpaRepository<Moneda, Long> {
}
