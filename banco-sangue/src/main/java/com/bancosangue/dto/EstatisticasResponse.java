
package com.bancosangue.dto;

import java.util.Map;

public record EstatisticasResponse(
        Map<String, Long> porEstado,
        Map<String, Double> imcPorFaixa,
        Map<String, Double> percentualObesos,
        Map<String, Double> mediaIdadePorTipoSanguineo,
        Map<String, Long> doadoresPorTipoReceptor
) {}