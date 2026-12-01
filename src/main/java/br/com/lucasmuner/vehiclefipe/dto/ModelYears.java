package br.com.lucasmuner.vehiclefipe.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ModelYears(
        @JsonAlias("code") String code,
        @JsonAlias("name") String name
) implements ICodeName {}
