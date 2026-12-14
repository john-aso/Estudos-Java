package com.example.screnn_soud_musij.model;


import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosMusicas(@JsonAlias("trackName") String nomeMusica,
                           @JsonAlias("artistName") String nomeArtista,
                           @JsonAlias("trackTimeMillis") String duracao,
                           @JsonAlias("primaryGenreName") String genero) {
}
