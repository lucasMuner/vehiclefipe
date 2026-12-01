package br.com.lucasmuner.vehiclefipe.service;

import tools.jackson.core.type.TypeReference;

public interface IMapper {
    <T> T mapData(String json, Class<T> clss);
    <T> T mapDataType(String json, TypeReference<T> type);
}
