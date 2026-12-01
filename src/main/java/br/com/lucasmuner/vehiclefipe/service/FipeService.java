package br.com.lucasmuner.vehiclefipe.service;

import br.com.lucasmuner.vehiclefipe.dto.Brands;
import br.com.lucasmuner.vehiclefipe.dto.Fipe;
import br.com.lucasmuner.vehiclefipe.dto.ModelYears;
import br.com.lucasmuner.vehiclefipe.dto.Models;
import br.com.lucasmuner.vehiclefipe.model.Vehicle;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;

import java.util.List;

@Service
public class FipeService {

    private final String BASE_URL = "https://fipe.parallelum.com.br/api/v2";
    private final ApiService apiService;
    private final MapperService mapperService;

    public FipeService(ApiService apiService, MapperService mapperService) {
        this.apiService = apiService;
        this.mapperService = mapperService;
    }

    public List<Brands> findBrands(String type) {
        String json = apiService.returnResponseJSON(brandsUrl(type));
        return mapperService.mapDataType(json, new TypeReference<>() {});
    }

    public List<Models> findModels(String type, String brand) {
        String json = apiService.returnResponseJSON(modelsUrl(type, brand));
        return mapperService.mapDataType(json, new TypeReference<>() {});
    }

    public List<ModelYears> findYears(String type, String brand, String model) {
        String json = apiService.returnResponseJSON(yearsUrl(type, brand, model));
        return mapperService.mapDataType(json, new TypeReference<>() {});
    }

    private Fipe findVehicle(String type, String brand, String model, String yearCode) {
        String json = apiService.returnResponseJSON(yearsUrl(type, brand, model) + "/" + yearCode);
        return mapperService.mapData(json, Fipe.class);
    }

    public List<Vehicle> findVehicles(String type, String brand, String model) {
        return findYears(type, brand, model).stream()
                .map(year -> findVehicle(type, brand, model, year.code()))
                .map(fipe -> new Vehicle(type, fipe.model(), fipe.brand(), fipe.price(), fipe.year()))
                .toList();
    }

    private String brandsUrl(String type) {
        return BASE_URL + "/" + type + "/brands";
    }

    private String modelsUrl(String type, String brand) {
        return brandsUrl(type) + "/" + brand + "/models";
    }

    private String yearsUrl(String type, String brand, String model) {
        return modelsUrl(type, brand) + "/" + model + "/years";
    }
}
