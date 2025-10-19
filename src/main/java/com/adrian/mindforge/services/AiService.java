package com.adrian.mindforge.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class AiService {

    private final String API_KEY = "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";
    private final String OPENROUTER_URL = "https://openrouter.ai/api/v1/chat/completions";
    private final ObjectMapper objectMapper = new ObjectMapper();

    public Map<String, Object> generarReto(String tema, String dificultad, String temas) {
        String prompt = String.format(
                """
                        Eres un generador de retos creativos y educativos.
                        Debes crear UN solo reto completamente original y autocontenido.

                        ### Contexto
                        El reto debe estar 100%% centrado en el tema: *%s*.
                        No generes nada que no esté directamente relacionado con ese tema.
                        No incluyas ejemplos de otros ámbitos o áreas. Si el tema es muy general, elige un subtema concreto dentro del mismo.

                        ### Instrucciones
                        1. El nivel de dificultad debe ser *%s* (ajusta la profundidad, complejidad y extensión acorde).
                        2. Evita repetir ideas, descripciones o ejemplos usados anteriormente.
                        3. No menciones que eres una IA ni que estás generando el reto.
                        4. No incluyas texto adicional fuera del JSON.
                        5. El reto debe ser desafiante, claro y evaluable.

                        ### Formato de salida
                        Responde únicamente con un objeto JSON válido (sin texto adicional):
                        {
                          "titulo": "...",
                          "descripcion": "...",
                          "instrucciones": "...",
                          "nivel": "..."
                        }

                        ### Historial de retos anteriores
                        %s

                        Genera un nuevo reto totalmente distinto a los anteriores y estrictamente relacionado con el tema solicitado.
                        """,
                tema, dificultad, temas);

        return parseJsonToMap(getAIResponse(prompt));
    }

    public Map<String, Object> evaluar(String descripcion, String instrucciones, String respuesta) {
        String prompt = String.format("""
                Eres un evaluador experto de retos y desafíos educativos.
                Tu tarea es analizar y calificar la respuesta de un usuario con base en el reto planteado.

                🎯 Objetivo:
                Evaluar la calidad, claridad, coherencia y precisión de la respuesta del usuario,
                teniendo en cuenta el tema y la dificultad del reto. No seas tan radical con las respuestas,
                recuerda que es para estudiantes.


                🧩 Datos del reto y la respuesta:
                Reto:
                %s

                Instrucciones:
                %s

                Respuesta del usuario:
                %s

                📊 Criterios de evaluación:
                1. Claridad y coherencia de la respuesta.
                2. Exactitud o profundidad (según el tipo de reto).
                3. Cumplimiento de las instrucciones.
                4. Originalidad o razonamiento, si aplica.
                5. Nivel de detalle en función de la dificultad.

                📋 Formato de salida (usa exactamente este JSON):
                {
                  "score": number,      // número entero de 0 a 100
                  "feedback": "string" // breve comentario con observaciones constructivas
                }

                ⚠ Indicaciones:
                - Sé justo y objetivo.
                - Si la respuesta es incorrecta o incompleta, explica brevemente por qué.
                - No agregues campos distintos al formato solicitado.
                - No repitas el texto del reto ni de la respuesta.
                - No incluyas otra cosa que no sea el JSON (como el texto 'JSON' como encabezado).
                """, descripcion, instrucciones, respuesta);

        return parseJsonToMap(getAIResponse(prompt));
    }

    private String getAIResponse(String userMessage) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + API_KEY);
            headers.set("HTTP-Referer", "http://localhost:8080");
            headers.set("X-Title", "Spring AI App");

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "openai/gpt-4o-mini");

            List<Map<String, String>> messages = new ArrayList<>();
            messages.add(Map.of("role", "user", "content", userMessage));
            requestBody.put("messages", messages);

            requestBody.put("max_tokens", 5000);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            String rawResponse = restTemplate.postForObject(OPENROUTER_URL, entity, String.class);

            return extractContentFromJson(rawResponse);

        } catch (Exception e) {
            return "Error al contactar con la AI: " + e.getMessage();
        }
    }

    private String extractContentFromJson(String jsonResponse) {
        try {
            // Parsear el JSON completo
            Map<String, Object> responseMap = objectMapper.readValue(jsonResponse, Map.class);

            // Navegar por la estructura: choices -> message -> content
            List<Map<String, Object>> choices = (List<Map<String, Object>>) responseMap.get("choices");
            if (choices != null && !choices.isEmpty()) {
                Map<String, Object> firstChoice = choices.get(0);
                Map<String, Object> message = (Map<String, Object>) firstChoice.get("message");
                String content = (String) message.get("content");

                // Limpiar y retornar el contenido
                return cleanContent(content);
            }

            return "No se encontró respuesta en el JSON";

        } catch (Exception e) {
            // Si falla el parsing, intentar método alternativo
            return extractContentFallback(jsonResponse);
        }

    }

    private String extractContentFallback(String jsonResponse) {
        try {
            // Método más robusto usando expresiones regulares
            String pattern = "\"content\":\"(.*?)\"";
            java.util.regex.Pattern r = java.util.regex.Pattern.compile(pattern, java.util.regex.Pattern.DOTALL);
            java.util.regex.Matcher m = r.matcher(jsonResponse);

            if (m.find()) {
                return cleanContent(m.group(1));
            }

            return "No se pudo extraer el contenido";
        } catch (Exception e) {
            return "Error en parsing: " + e.getMessage();
        }
    }

    private String cleanContent(String content) {
        if (content == null)
            return "";

        // Reemplazar secuencias de escape
        return content
                .replace("\\n", "\n")
                .replace("\\\"", "\"")
                .replace("\\'", "'")
                .replace("\\\\", "\\")
                .replace("\\t", "\t")
                .trim();
    }

    private Map<String, Object> parseJsonToMap(String aiResponse) {
        try {
            int start = aiResponse.indexOf("{");
            int end = aiResponse.lastIndexOf("}");

            if (start == -1 || end == -1 || start > end)
                throw new IllegalArgumentException("No se encontro JSON en la respuesta");

            String jsonString = aiResponse.substring(start, end + 1);
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> map = mapper.readValue(jsonString, Map.class);

            return map;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
