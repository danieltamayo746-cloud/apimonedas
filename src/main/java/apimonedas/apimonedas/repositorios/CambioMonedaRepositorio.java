package apimonedas.apimonedas.repositorios;

import apimonedas.apimonedas.entidades.CambioMoneda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, Long> {

    @Query("SELECT c FROM CambioMoneda c WHERE c.moneda.sigla = :sigla AND c.fecha BETWEEN :desde AND :hasta")
    List<CambioMoneda> buscarPorPeriodoYSigla(
        @Param("sigla") String sigla,
        @Param("desde") LocalDate desde,
        @Param("hasta") LocalDate hasta
    );
}
