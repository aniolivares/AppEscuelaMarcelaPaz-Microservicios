package cl.duoc.ms_resultados.service;

import cl.duoc.ms_resultados.client.DesafioClient;
import cl.duoc.ms_resultados.dto.IntentoRequestDTO;
import cl.duoc.ms_resultados.dto.IntentoResponseDTO;
import cl.duoc.ms_resultados.dto.IntentoResultadoDTO;
import cl.duoc.ms_resultados.dto.PautaDTO;
import cl.duoc.ms_resultados.dto.PreguntaPautaDTO;
import cl.duoc.ms_resultados.dto.RespuestaRequestDTO;
import cl.duoc.ms_resultados.model.Intento;
import cl.duoc.ms_resultados.model.RespuestaIntento;
import cl.duoc.ms_resultados.repository.IntentoRepository;
import cl.duoc.ms_resultados.repository.RespuestaIntentoRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class IntentoService {

    private static final Logger log = LoggerFactory.getLogger(IntentoService.class);
    private static final int PORCENTAJE_APROBACION = 75;

    private final IntentoRepository intentoRepository;
    private final RespuestaIntentoRepository respuestaRepository;
    private final PokemonService pokemonService;
    private final DesafioClient desafioClient;

    private IntentoResponseDTO toResponse(Intento i) {
        return IntentoResponseDTO.builder()
                .id(i.getId())
                .estudianteId(i.getEstudianteId())
                .desafioId(i.getDesafioId())
                .asignaturaId(i.getAsignaturaId())
                .correctas(i.getCorrectas())
                .total(i.getTotal())
                .porcentaje(i.getPorcentaje())
                .aprobado(i.getAprobado())
                .fecha(i.getFecha())
                .build();
    }

    @Transactional
    public IntentoResultadoDTO registrar(IntentoRequestDTO dto) {
        Long estudianteId = dto.getEstudianteId();
        Long desafioId = dto.getDesafioId();
        log.info("Registrando intento del estudiante {} en el desafío {}", estudianteId, desafioId);

        PautaDTO pauta = desafioClient.obtenerPauta(desafioId);

        if (!Boolean.TRUE.equals(pauta.getActivo())) {
            throw new RuntimeException("El desafío no está disponible");
        }
        if (pauta.getPreguntas() == null || pauta.getPreguntas().isEmpty()) {
            throw new RuntimeException("El desafío no tiene preguntas");
        }

        long intentosUsados = intentoRepository.countByEstudianteIdAndDesafioId(estudianteId, desafioId);
        if (intentosUsados >= pauta.getIntentosMaximos()) {
            throw new RuntimeException("Ya usaste los " + pauta.getIntentosMaximos() + " intentos de este desafío");
        }

        boolean yaAprobadoAntes = intentoRepository
                .existsByEstudianteIdAndDesafioIdAndAprobadoTrue(estudianteId, desafioId);

        Map<Long, String> respuestasDadas = new HashMap<>();
        for (RespuestaRequestDTO r : dto.getRespuestas()) {
            respuestasDadas.put(r.getPreguntaId(), r.getRespuesta());
        }

        int total = pauta.getPreguntas().size();
        int correctas = 0;
        for (PreguntaPautaDTO p : pauta.getPreguntas()) {
            if (p.getRespuestaCorrecta().equals(respuestasDadas.get(p.getId()))) {
                correctas++;
            }
        }
        boolean aprobado = correctas * 100 >= PORCENTAJE_APROBACION * total;
        int porcentaje = Math.round(correctas * 100f / total);

        Intento intento = intentoRepository.save(Intento.builder()
                .estudianteId(estudianteId)
                .desafioId(desafioId)
                .asignaturaId(pauta.getAsignaturaId())
                .correctas(correctas)
                .total(total)
                .porcentaje(porcentaje)
                .aprobado(aprobado)
                .fecha(LocalDateTime.now())
                .build());

        for (PreguntaPautaDTO p : pauta.getPreguntas()) {
            String dada = respuestasDadas.get(p.getId());
            respuestaRepository.save(RespuestaIntento.builder()
                    .intento(intento)
                    .preguntaId(p.getId())
                    .respuestaDada(dada)
                    .esCorrecta(p.getRespuestaCorrecta().equals(dada))
                    .build());
        }

        Integer pokemonId = null;
        if (aprobado && !yaAprobadoAntes) {
            pokemonId = pokemonService.otorgar(estudianteId, pauta.getAsignaturaId(), desafioId, intento.getId());
        }

        int usados = (int) intentosUsados + 1;
        return IntentoResultadoDTO.builder()
                .intentoId(intento.getId())
                .correctas(correctas)
                .total(total)
                .porcentaje(porcentaje)
                .aprobado(aprobado)
                .intentosUsados(usados)
                .intentosRestantes(pauta.getIntentosMaximos() - usados)
                .pokemonId(pokemonId)
                .build();
    }

    public List<IntentoResponseDTO> buscar(Long estudianteId, Long asignaturaId, Long desafioId) {
        return intentoRepository.buscar(estudianteId, asignaturaId, desafioId).stream()
                .map(this::toResponse)
                .toList();
    }
}
