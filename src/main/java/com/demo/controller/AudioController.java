package com.demo.controller;

import com.demo.service.SpeechService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@RestController
public class AudioController {

    private final SpeechService speechService;

    public AudioController(SpeechService speechService) {
        this.speechService = speechService;
    }

    // Endpoint principal para upload de audio
    @PostMapping("/transcrever")
    public Map<String, String> transcrever(
            @RequestParam("audio") MultipartFile arquivo,
            @RequestParam(defaultValue = "pt-BR") String idioma) {
        
        Map<String, String> resposta = new HashMap<>();
        
        if (arquivo.isEmpty()) {
            resposta.put("erro", "Arquivo vazio");
            return resposta;
        }
        
        System.out.println("Processando arquivo: " + arquivo.getOriginalFilename());
        
        String transcricao = speechService.transcreverAudio(arquivo, idioma);
        resposta.put("texto", transcricao);
        
        return resposta;
    }
    
    // Endpoint de teste
    @GetMapping("/teste")
    public Map<String, String> teste(@RequestParam(defaultValue = "olá mundo") String frase) {
        Map<String, String> resposta = new HashMap<>();
        resposta.put("resultado", speechService.transcreverSimulado(frase));
        resposta.put("status", "funcionando");
        return resposta;
    }
    
    // Verificação simples
    @GetMapping("/ping")
    public String ping() {
        return "API funcionando!";
    }
}