package com.bancosangue.service;

import com.bancosangue.dto.EstatisticasResponse;
import com.bancosangue.entity.Candidato;
import com.bancosangue.repository.CandidatoRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class EstatisticasService {

    private final CandidatoRepository repository;

    public EstatisticasService(CandidatoRepository repository) {
        this.repository = repository;
    }

    public EstatisticasResponse gerar() {

        List<Candidato> candidatos = repository.findAll();

        /* ===============================
           POR ESTADO
        =============================== */
        Map<String, Long> porEstado =
                candidatos.stream()
                        .filter(c -> c.getEstado() != null)
                        .collect(Collectors.groupingBy(
                                Candidato::getEstado,
                                Collectors.counting()
                        ));

        /* ===============================
           IMC POR FAIXA
        =============================== */
        Map<String, Double> imcPorFaixa =
                candidatos.stream()
                        .filter(c -> c.getIdade() != null && c.getAltura() != null && c.getPeso() != null)
                        .collect(Collectors.groupingBy(
                                c -> faixaEtaria(c.getIdade()),
                                Collectors.averagingDouble(Candidato::getImc)
                        ));

        /* ===============================
           PERCENTUAL DE OBESOS
        =============================== */
        Map<String, Double> percentualObesos =
                candidatos.stream()
                        .filter(c -> c.getSexo() != null)
                        .collect(Collectors.groupingBy(
                                Candidato::getSexo,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        lista -> {
                                            long obesos = lista.stream()
                                                    .filter(Candidato::isObeso)
                                                    .count();
                                            return (obesos * 100.0) / lista.size();
                                        }
                                )
                        ));

        /* ===============================
           🔥 NOVA FEATURE 1
           Média de idade por tipo sanguíneo
        =============================== */
        Map<String, Double> mediaIdadePorTipoSanguineo =
                candidatos.stream()
                        .filter(c -> c.getTipoSanguineo() != null && c.getIdade() != null)
                        .collect(Collectors.groupingBy(
                                Candidato::getTipoSanguineo,
                                Collectors.averagingInt(Candidato::getIdade)
                        ));

        /* ===============================
           🔥 NOVA FEATURE 2
           Doadores por tipo receptor
        =============================== */
        Map<String, Long> doadoresPorTipoReceptor =
                calcularDoadoresPorReceptor(candidatos);

        /* ===============================
           RETORNO EM RECORD
        =============================== */
        return new EstatisticasResponse(
                porEstado,
                imcPorFaixa,
                percentualObesos,
                mediaIdadePorTipoSanguineo,
                doadoresPorTipoReceptor
        );
    }

    /* ===============================
       HELPERS
    =============================== */

    private String faixaEtaria(int idade) {
        if (idade <= 29) return "20-29";
        if (idade <= 39) return "30-39";
        if (idade <= 49) return "40-49";
        if (idade <= 59) return "50-59";
        return "60+";
    }

    private Map<String, Long> calcularDoadoresPorReceptor(List<Candidato> candidatos) {

        Map<String, Set<String>> compatibilidade = Map.of(
                "A+", Set.of("A+", "A-", "O+", "O-"),
                "A-", Set.of("A-", "O-"),
                "B+", Set.of("B+", "B-", "O+", "O-"),
                "B-", Set.of("B-", "O-"),
                "AB+", Set.of("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"),
                "AB-", Set.of("A-", "B-", "AB-", "O-"),
                "O+", Set.of("O+", "O-"),
                "O-", Set.of("O-")
        );

        Map<String, Long> resultado = new LinkedHashMap<>();

        for (String receptor : compatibilidade.keySet()) {
            long total = candidatos.stream()
                    .filter(c -> compatibilidade.get(receptor).contains(c.getTipoSanguineo()))
                    .count();
            resultado.put(receptor, total);
        }

        return resultado;
    }
}