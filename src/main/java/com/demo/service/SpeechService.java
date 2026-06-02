package com.demo.service;

import com.google.cloud.speech.v1.*;
import com.google.protobuf.ByteString;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class SpeechService {

    public String transcreverAudio(MultipartFile arquivo, String idioma) {
        try {
            // Pega os bytes do arquivo
            byte[] dadosAudio = arquivo.getBytes();
            
            // Configura o reconhecimento
            RecognitionConfig config = RecognitionConfig.newBuilder()
                .setEncoding(RecognitionConfig.AudioEncoding.LINEAR16)
                .setSampleRateHertz(16000)
                .setLanguageCode(idioma)
                .build();
            
            // Prepara o audio
            RecognitionAudio audio = RecognitionAudio.newBuilder()
                .setContent(ByteString.copyFrom(dadosAudio))
                .build();
            
            // Faz o reconhecimento
            SpeechClient client = SpeechClient.create();
            RecognizeResponse resposta = client.recognize(config, audio);
            
            // Junta os resultados
            StringBuilder textoCompleto = new StringBuilder();
            List<SpeechRecognitionResult> resultados = resposta.getResultsList();
            
            for (SpeechRecognitionResult resultado : resultados) {
                String transcricao = resultado.getAlternativesList().get(0).getTranscript();
                textoCompleto.append(transcricao).append(" ");
            }
            
            client.close();
            return textoCompleto.toString().trim();
            
        } catch (Exception e) {
            System.out.println("Erro ao processar audio: " + e.getMessage());
            return "Erro: " + e.getMessage();
        }
    }
    
    // Método simples para teste sem precisar do Google Cloud
    public String transcreverSimulado(String frase) {
        // Simula um processamento
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        return "Transcrição simulada: " + frase;
    }
}