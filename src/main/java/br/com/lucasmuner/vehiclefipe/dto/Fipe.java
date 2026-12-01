package br.com.lucasmuner.vehiclefipe.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Fipe(
        @JsonAlias("brand") String brand,
        @JsonAlias("model") String model,
        @JsonAlias("modelYear") String year,
        @JsonAlias("price") String price
) {}
