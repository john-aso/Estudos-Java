package com.example.screnn_soud_musij.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosArtistas(@JsonAlias("strArtist") String nomeArtista,
                            @JsonAlias("strLabel") String gravadora,
                            @JsonAlias("intBornYear") String anoNascimento,
                            @JsonAlias("strGenre") String estiloMusical) {

}
