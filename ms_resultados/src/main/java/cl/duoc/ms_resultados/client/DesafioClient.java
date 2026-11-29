package cl.duoc.ms_resultados.client;

import cl.duoc.ms_resultados.dto.PautaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-desafios", url = "${ms.desafios.url}")
public interface DesafioClient {

    @GetMapping("/api/desafios/{id}/pauta")
    PautaDTO obtenerPauta(@PathVariable("id") Long id);
}
