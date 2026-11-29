package com.example.definition.model;

import tools.jackson.databind.JsonNode;

import java.util.List;

public record FormPayload(List<JsonNode> sections, List<JsonNode> forms) {
}
