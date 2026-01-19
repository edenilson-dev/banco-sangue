package com.bancosangue.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CandidatoImportDto(

        String nome,
        String cpf,
        String rg,
        String sexo,
        String mae,
        String pai,
        String email,
        String estado,
        String cidade,
        String bairro,
        String endereco,
        String cep,
        String telefone,

        Double altura,
        Double peso,

        @JsonProperty("tipo_sanguineo")
        String tipoSanguineo,

        @JsonProperty("data_nasc")
        String dataNascimento
) {}