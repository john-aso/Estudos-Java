package com.example.screnn_soud_musij.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosRespostaItunes(@JsonAlias("results") List<DadosMusicas> musicas) {
}