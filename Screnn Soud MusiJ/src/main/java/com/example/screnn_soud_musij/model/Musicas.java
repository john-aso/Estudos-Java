package com.example.screnn_soud_musij.model;

import jakarta.persistence.*;

@Entity
@Table(name = "musicas")
public class Musicas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nomeMusica;

    private double duracao;
    private String genero;

    @ManyToOne
    private Artistas artista;


    public Musicas() {}

    public Musicas(DadosMusicas dadosMusicas) {
        this.nomeMusica = dadosMusicas.nomeMusica();
        this.genero = dadosMusicas.genero();
        this.duracao = dadosMusicas.duracao() != null
                ? Integer.parseInt(dadosMusicas.duracao())
                : 0;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeMusica() {
        return nomeMusica;
    }

    public void setNomeMusica(String nomeMusica) {
        this.nomeMusica = nomeMusica;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Artistas getArtista() {
        return artista;
    }

    public void setArtista(Artistas artista) {
        this.artista = artista;
    }

    @Override
    public String toString() {
        return "Música: " + nomeMusica + '\'' +
                " Artista: " + (artista != null ? artista.getNomeArtista() : "N/A") + '\'' +
                " Duração (mn): " + String.format("%.2f", duracao / 60000) +
                " Gênero: " + genero + '\'';
    }
}