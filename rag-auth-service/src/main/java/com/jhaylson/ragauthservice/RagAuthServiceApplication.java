package com.jhaylson.ragauthservice;

import com.jhaylson.ragauthservice.service.IaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RagAuthServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RagAuthServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner executarTeste(IaService iaService) {
        return args -> {
            System.out.println("\n==================================================");
            System.out.println("☕ SIMULANDO REQUISIÇÃO CORPORATIVA VIA JAVA");
            System.out.println("==================================================");

            String perguntaUsuario = "Até que horas trabalha a equipe de suporte?";
            String departamentoUsuario = "TI"; 

            String respostaDaIa = iaService.consultarIA(perguntaUsuario, departamentoUsuario);

            System.out.println("\n🤖 RESPOSTA RETORNADA PELO MICROSSERVIÇO PYTHON:");
            System.out.println(respostaDaIa);
            System.out.println("==================================================\n");
        };
    }
}
