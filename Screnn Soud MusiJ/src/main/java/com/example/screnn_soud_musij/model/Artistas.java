package com.example.screnn_soud_musij.model;

import jakarta.persistence.*;

@Entity
@Table(name = "artistas")
public class Artistas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String nomeArtista;

    private String gravadora;
    private Integer anoNascimento;
    private String estiloMusical;

    public Artistas() {}

    public Artistas(DadosArtistas dadosArtistas) {
        this.nomeArtista = dadosArtistas.nomeArtista();
        this.gravadora = dadosArtistas.gravadora();
        this.estiloMusical = dadosArtistas.estiloMusical();
        // Trata caso o ano venha nulo da API
        this.anoNascimento = dadosArtistas.anoNascimento() != null
                ? Integer.parseInt(dadosArtistas.anoNascimento())
                : 0;
    }
    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }

    public String getGravadora() {
        return gravadora;
    }

    public void setGravadora(String gravadora) {
        this.gravadora = gravadora;
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public String getEstiloMusical() {
        return estiloMusical;
    }

    public void setEstiloMusical(String estiloMusical) {
        this.estiloMusical = estiloMusical;
    }

    @Override
    public String toString() {
        return
                "Nome Artista: " + nomeArtista +
                " Gravadora: " + gravadora +
                " Ano Nascimento: " + anoNascimento +
                " Estilo Musical: " + estiloMusical;
    }
}
