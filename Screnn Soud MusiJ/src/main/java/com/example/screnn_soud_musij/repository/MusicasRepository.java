package com.example.screnn_soud_musij.repository;

import com.example.screnn_soud_musij.model.Musicas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MusicasRepository extends JpaRepository<Musicas, Long> {

    @Query("SELECT m FROM Musicas m ORDER BY m.nomeMusica ASC")
    List<Musicas> listarPlaylistOrdenada();

}
