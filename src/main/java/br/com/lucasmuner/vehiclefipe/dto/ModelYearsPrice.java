package br.com.lucasmuner.vehiclefipe.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ModelYearsPrice(
        @JsonAlias("code") String code,
        @JsonAlias("name") String name
) implements ICodeName {}
