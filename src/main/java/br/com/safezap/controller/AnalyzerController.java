package br.com.safezap.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.safezap.service.AnalyzerService;

import java.util.Map;

@RestController
@RequestMapping("/analisar")
@RequiredArgsConstructor
public class AnalyzerController {
    private final AnalyzerService service;

    @PostMapping
    public Map<String,String> toAnalyze(@RequestBody Map<String, String> body) {
        String message = body.get("mensagem");

        String response = service.messageToAnalyze(message);

        return Map.of("resposta", response);
    }
}
