package com.bancosangue.service;

import com.bancosangue.dto.CandidatoImportDto;
import com.bancosangue.entity.Candidato;
import com.bancosangue.repository.CandidatoRepository;
import com.bancosangue.util.IdadeUtil;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class ImportacaoService {

    private static final int BATCH_SIZE = 500;

    private final CandidatoRepository repository;
    private final EntityManager entityManager;
    private final ObjectMapper mapper;

    public ImportacaoService(
            CandidatoRepository repository,
            EntityManager entityManager
    ) {
        this.repository = repository;
        this.entityManager = entityManager;
        this.mapper = new ObjectMapper();
    }

    @Transactional
    public void importar(InputStream inputStream) throws Exception {

        JsonFactory factory = mapper.getFactory();
        JsonParser parser = factory.createParser(inputStream);

        List<Candidato> batch = new ArrayList<>(BATCH_SIZE);

        parser.nextToken(); // START_ARRAY

        while (parser.nextToken() == JsonToken.START_OBJECT) {

            CandidatoImportDto dto =
                    mapper.readValue(parser, CandidatoImportDto.class);

            Candidato c = new Candidato();
            c.setNome(dto.nome());
            c.setCpf(dto.cpf());
            c.setRg(dto.rg());
            c.setSexo(dto.sexo());
            c.setMae(dto.mae());
            c.setPai(dto.pai());
            c.setEmail(dto.email());
            c.setEstado(dto.estado());
            c.setCidade(dto.cidade());
            c.setBairro(dto.bairro());
            c.setEndereco(dto.endereco());
            c.setCep(dto.cep());
            c.setTelefone(dto.telefone());
            c.setAltura(dto.altura());
            c.setPeso(dto.peso());
            c.setTipoSanguineo(dto.tipoSanguineo());
            c.setDataNascimento(dto.dataNascimento());
            c.setIdade(IdadeUtil.calcularIdade(dto.dataNascimento()));

            batch.add(c);

            if (batch.size() >= BATCH_SIZE) {
                repository.saveAll(batch);
                repository.flush();
                entityManager.clear();
                batch.clear();
            }
        }

        if (!batch.isEmpty()) {
            repository.saveAll(batch);
            repository.flush();
            entityManager.clear();
        }
    }
}