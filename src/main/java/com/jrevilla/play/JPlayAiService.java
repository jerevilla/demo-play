package com.jrevilla.play;

import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface JPlayAiService {

    @UserMessage("""
            Genera un saludo de bienvenida a la plataforma de Gestión de peliculas JPlay.
            Usa menos de 120 caracteres y hazlo con un estilo basado en Platzi.
             """)
    String generateGreeting();
}
