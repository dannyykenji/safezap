package br.com.safezap.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import br.com.safezap.util.LinkExtractor;
import br.com.safezap.util.LinkAnalyzer;

@Service
@RequiredArgsConstructor
public class AnalyzerService {

    private final AIService aiService;

    public String messageToAnalyze(String message){

        int score = 0;

        if (message.toLowerCase().contains("pix")) score += 3;
        if (message.toLowerCase().contains("urgente")) score += 2;

        String link = LinkExtractor.extract(message);

        if(link != null) {
            var linkToAnalyze =  LinkAnalyzer.toAnalyze(link);
            score += (int) linkToAnalyze.get("risco");
        }

        if (score >= 5) {
            return """
CUIDADO!

Essa mensagem tem sinais de golpe.

Motivos:
- Pedido de dinheiro
- Urgência

Evite agir sem confirmar.
""";
        }

        message = message.replaceAll("[^\\x20-\\x7E]", " ");

        return aiService.analyzeAI(message);
    }
}
