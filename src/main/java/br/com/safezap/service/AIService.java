package br.com.safezap.service;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

@Service
public class AIService {

    public String analyzeAI(String message) {

        try {
            String prompt = """
Você é um especialista em detectar golpes digitais no Brasil, para ajudar pessoas idosas a se prevenir de golpes, use uma linguage clara e simples.

Analise a mensagem abaixo:

""" + message + """

Classifique e responda EXATAMENTE neste formato:
CUIDADO ou SEGURO
Risco: (baixo, médio ou alto)
Tipo: (ex: golpe do PIX, phishing, falso suporte, etc)
Motivo: explique de forma simples e curta, voce vai ajudar uma pessoa idosa
Dica: orientação clara e curta para evitar o golpe
Se houver dúvida, classifique como CUIDADO.
Nunca responda SEGURO em caso de incerteza.
Use linguagem simples, como se estivesse explicando para um idoso.
Responda em português.
""";

            ObjectMapper mapper = new ObjectMapper();

            Map<String, Object> body = new HashMap<>();
            body.put("model", "mistral");
            body.put("prompt", prompt);
            body.put("stream", false);
            body.put("temperature", 0.0);
            body.put("top_p", 1.0);

            String json = mapper.writeValueAsString(body);

            // 🌐 Requisição HTTP
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:11434/api/generate"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonNode node = mapper.readTree(response.body());

            String answer = node.get("response").asText();

            return answer.trim();

        } catch (Exception e)  {
            e.printStackTrace();
            return "Erro ao consultar IA";
        }
    }

}
