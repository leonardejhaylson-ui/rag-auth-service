package com.jhaylson.ragauthservice.service;

import com.jhaylson.ragauthservice.dto.ConsultaDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

@Service
public class IaService {

    // Mudamos de 127.0.0.1 para localhost para destravar o firewall do Windows
    private final String PYTHON_API_URL = "http://localhost:8000/api/busca";

    public String consultarIA(String pergunta, String departamentoDoUsuario) {
        RestTemplate restTemplate = new RestTemplate();
        ConsultaDTO corpoDaRequisicao = new ConsultaDTO(pergunta, departamentoDoUsuario);

        try {
            System.out.println("☕ Java disparando requisição para o Microsserviço Python...");
            ResponseEntity<String> resposta = restTemplate.postForEntity(PYTHON_API_URL, corpoDaRequisicao, String.class);
            return resposta.getBody();
        } catch (Exception e) {
            return "❌ Erro ao conectar com o microsserviço de IA: " + e.getMessage();
        }
    }
}
