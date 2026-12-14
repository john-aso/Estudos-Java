package com.example.screnn_soud_musij.service;

public interface IConverteDados {
    <T> T  obterDados(String json, Class<T> classe);
}
