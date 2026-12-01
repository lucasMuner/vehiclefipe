package br.com.lucasmuner.vehiclefipe.service;

import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class MapperService implements IMapper{
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T mapData(String json, Class<T> clss) {
        try {
            return mapper.readValue(json, clss);
        } catch (JacksonException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public <T> T mapDataType(String json, TypeReference<T> type) {
        try {
            return mapper.readValue(json, type);
        } catch (JacksonException e) {
            throw new IllegalStateException("Erro ao converter o JSON: " + e.getMessage(), e);
        }
    }
}
