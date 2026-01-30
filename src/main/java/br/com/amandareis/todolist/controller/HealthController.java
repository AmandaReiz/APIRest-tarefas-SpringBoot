package br.com.amandareis.todolist.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@Tag(name = "Health", description = "Verificação de saúde da API")
public class HealthController {

    @GetMapping("/")
    @Operation(summary = "Status da API", description = "Retorna o status da API")
    public String health() {
        return "TodoList API está funcionando!";
    }

    @GetMapping("/health")
    @Operation(summary = "Health Check", description = "Verifica se a API está saudável")
    public String healthCheck() {
        return "{\"status\": \"UP\"}";
    }
}
