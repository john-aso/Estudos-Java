package com.example.screnn_soud_musij.service;

import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;

public class ConsultaChatGPT {

    private static final OpenAIClient client =
            OpenAIOkHttpClient.fromEnv();

    public static String obterBioArtista(String texto) {

        ResponseCreateParams params = ResponseCreateParams.builder()
                .instructions("""
                        Você é uma enciclopédia musical.
                        Escreva UM ÚNICO parágrafo fluido e informativo (entre 600 e 800 caracteres),
                        em texto puro (sem Markdown, sem tópicos, sem asteriscos ou hashtags).
                        Aborde origem, estilo musical, como iniciou a carreira, principais álbuns e maiores sucessos.
                        Não inclua saudações, perguntas, conclusões conversacionais ou menções a si mesmo.
                        """)
                .input("Biografia do artista: " + texto)
                .model(ChatModel.GPT_5_2)
                .build();

        Response resposta = client.responses().create(params);

        return resposta.output().stream()
                .flatMap(item -> item.message().stream())
                .flatMap(message -> message.content().stream())
                .flatMap(content -> content.outputText().stream())
                .map(outputText -> outputText.text())
                .findFirst()
                .orElse("");
    }
}