package com.example.definition.model;

import com.fasterxml.jackson.annotation.JsonRawValue;

import java.util.List;

public record FormDTO(String name, @JsonRawValue String definition, String hash, List<ViewDTO> viewDTOs) {

    public record ViewDTO(
            String id
            , String hash
            ,     @JsonRawValue String json) {
    }
}