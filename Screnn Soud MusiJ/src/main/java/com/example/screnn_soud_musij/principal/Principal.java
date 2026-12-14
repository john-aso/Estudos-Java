package com.example.screnn_soud_musij.principal;

import com.example.screnn_soud_musij.model.*;
import com.example.screnn_soud_musij.repository.ArtistaRepository;
import com.example.screnn_soud_musij.repository.MusicasRepository;
import com.example.screnn_soud_musij.service.ConsultaChatGPT;
import com.example.screnn_soud_musij.service.ConsumoApi;
import com.example.screnn_soud_musij.service.ConverteDados;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner leitura = new Scanner(System.in);
    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();
    private final String ENDERECO_ARTISTA = "https://www.theaudiodb.com/api/v1/json/123/search.php?s=";
    private final String ENDERECO_MUSICA = "https://itunes.apple.com/search?term=";


    private ArtistaRepository repositorio;
    private List<Artistas> artistas = new ArrayList<>();

    private MusicasRepository repository;
    private List<Musicas> musicas = new ArrayList<>();

    public Principal(ArtistaRepository repositorio, MusicasRepository repository) {
        this.repositorio = repositorio;
        this.repository = repository;
    }

    public void exibeMenu() {
        var opcao = -1;

        while (opcao != 0) {
            var menu = """
                    
                    1 - Cadastrar artistas
                    2 - Cadastrastar músicas
                    3 - Listar Músicas
                    4 - Buscar músicas por artistas
                    5 - Pesquisar dados sobre um artista                       
                    6 - Exibir Playlist (A-Z)
                    
                    0 - Sair...
                    
                    
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarArtista();
                    break;
                case 2:
                    cadastrarMusicas();
                    break;
                case 3:
                    listarMusicas();
                    break;
                case 4:
                    buscarMusicasPorArtistas();
                    break;
                case 5:
                    dadosSobreArtistas();
                    break;
                case 6:
                    exibirPlaylist();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção Invalida!!");

            }
        }


    }


    private void cadastrarArtista() {
        DadosArtistas dados = getDadosArtistas();
        Artistas artistas = new Artistas(dados);
        repositorio.save(artistas);
        System.out.println(artistas);

    }

    private DadosArtistas getDadosArtistas() {
        System.out.println("Digite o nome do artista para busca:");
        var nomeArtista = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO_ARTISTA + nomeArtista.replace(" ", "+"));
        DadosRespostaApi resposta = conversor.obterDados(json, DadosRespostaApi.class);
        return resposta.artistas().get(0);
    }

    private void cadastrarMusicas() {
        DadosMusicas dados = getDadosMusicas();
        Musicas musicas = new Musicas(dados);
        repository.save(musicas);
        System.out.println(musicas);
    }

    private DadosMusicas getDadosMusicas() {
        System.out.println("Digite o nome da musica para busca");
        var nomeMusica = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO_MUSICA + nomeMusica.replace(" ", "+") + "&entity=song&limit=5");
        DadosRespostaItunes resposta = conversor.obterDados(json, DadosRespostaItunes.class);
        return resposta.musicas().get(0);
    }

    private void listarMusicas() {
        musicas = repository.findAll();
        musicas.stream()
                .sorted(Comparator.comparing(Musicas::getNomeMusica))
                .forEach(System.out::println);
    }

    private void buscarMusicasPorArtistas() {

        List<DadosMusicas> musicasEncontradas = getMusicasPorArtista();

        if (musicasEncontradas != null && !musicasEncontradas.isEmpty()) {
            musicasEncontradas.stream()
                    .sorted(Comparator.comparing(DadosMusicas::nomeMusica))
                    .forEach(m -> System.out.println(
                            "Música: " + m.nomeMusica() +
                                    " | Artista: " + m.nomeArtista() +
                                    " | Gênero: " + m.genero()
                    ));
        } else {
            System.out.println("Nenhuma música encontrada para esse artista.");
        }
    }


    private List<DadosMusicas> getMusicasPorArtista() {
        System.out.println("Digite o nome do artista para buscar suas músicas:");
        var nomeArtista = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO_MUSICA + nomeArtista.replace(" ", "+") + "&entity=song&attribute=artistTerm&limit=15");
        DadosRespostaItunes resposta = conversor.obterDados(json, DadosRespostaItunes.class);
        return resposta.musicas();
    }

    private String formatarTextoConsole(String texto, int larguraMaxima) {
        StringBuilder resultado = new StringBuilder();
        int linhaAtual = 0;

        for (String palavra : texto.split(" ")) {
            if (linhaAtual + palavra.length() > larguraMaxima) {
                resultado.append("\n");
                linhaAtual = 0;
            }
            resultado.append(palavra).append(" ");
            linhaAtual += palavra.length() + 1;
        }
        return resultado.toString().trim();
    }

    private void dadosSobreArtistas() {
        System.out.println("Digite um artista para conhece-lo:");
        var nomeArtista = leitura.nextLine();
        var resposta = ConsultaChatGPT.obterBioArtista(nomeArtista.trim());

        System.out.println("\n--- Sobre o Artista ---");
        System.out.println(formatarTextoConsole(resposta, 80));
        System.out.println("-----------------------\n");
    }


    private void exibirPlaylist() {
        List<Musicas> playlist = repository.listarPlaylistOrdenada();

        if (playlist.isEmpty()) {
            System.out.println("Sua playlist ainda está vazia.");
            return;
        }

        System.out.println("\n=== MINHA PLAYLIST (A - Z) ===");
        for (int i = 0; i < playlist.size(); i++) {
            Musicas m = playlist.get(i);
            long totalSegundos = (long) m.getDuracao() / 1000;
            long minutos = totalSegundos / 60;
            long segundos = totalSegundos % 60;

            String nomeArtista = (m.getArtista() != null) ? m.getArtista().getNomeArtista() : "Artista desconhecido";

            System.out.printf("%d. %s - %s [%02d:%02d] (%s)%n",
                    (i + 1),
                    m.getNomeMusica(),
                    nomeArtista,
                    minutos,
                    segundos,
                    m.getGenero());
        }
        System.out.println("==============================\n");


    }
}