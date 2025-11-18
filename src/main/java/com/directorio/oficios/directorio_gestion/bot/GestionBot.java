package com.directorio.oficios.directorio_gestion.bot;

import com.directorio.oficios.directorio_gestion.controller.ProfesionalGestionController;
import com.directorio.oficios.directorio_gestion.model.Profesional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class GestionBot extends TelegramLongPollingBot {

    private final String botUsername;
    private final ProfesionalGestionController gestionController;

    public GestionBot(@Value("${telegram.bot.token.gestion}") String botToken,
                      @Value("${telegram.bot.username.gestion}") String botUsername,
                      ProfesionalGestionController gestionController) {
        super(botToken);
        this.botUsername = botUsername;
        this.gestionController = gestionController;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            if (messageText.startsWith("/registrar")) {
                handleRegistrarCommand(chatId, messageText);
            } else if (messageText.startsWith("/eliminar")) {
                handleEliminarCommand(chatId, messageText);
            } else {
                sendMessage(chatId, "Comandos disponibles: /registrar y /eliminar.");
            }
        }
    }

    private void handleRegistrarCommand(long chatId, String message) {
        sendMessage(chatId, "¡Llamada a /registrar ejecutada!");
    }

    private void handleEliminarCommand(long chatId, String message) {

        sendMessage(chatId, "¡Llamada a /eliminar ejecutada!");
    }

    private void sendMessage(long chatId, String text) {
    }
}