package org.example.Bot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class Finance extends TelegramLongPollingBot {

    @Override
    public String getBotUsername() {
        return "CashCtrlFZBot";
    }

    @Override
    public String getBotToken() {
        return "8568926605:AAFg5AVCokAIH-mjERU5ZZs0N4tX-CY_-Ek";
    }

    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage() && update.getMessage().hasText()) {

            String text = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();


            if (text.equals("/start")) {

                SendMessage message = new SendMessage();
                message.setChatId(String.valueOf(chatId));

                message.setText("""
💰 Pulingiz qayerga sarflanayotganini bilishni xohlaysizmi?

Keling, 7 kun ichida pulingizni nazorat qilishni birga o‘rganamiz.

Siz bu yerda:
• Xarajatlarni tartibli yuritasiz  
• Maoshingizni to‘g‘ri taqsimlaysiz  
• Moliyaviy odatlarni shakllantirasiz  

Boshlash uchun quyidagi tugmani bosing 👇
""");

                ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup();
                keyboard.setResizeKeyboard(true);

                KeyboardRow row = new KeyboardRow();
                row.add("🚀 Boshlash");

                List<KeyboardRow> rows = new ArrayList<>();
                rows.add(row);

                keyboard.setKeyboard(rows);
                message.setReplyMarkup(keyboard);

                send(message);
            }


            else if (text.equals("🚀 Boshlash")) {

                SendMessage message = new SendMessage();
                message.setChatId(String.valueOf(chatId));
                message.setText("Asosiy menyu 👇");

                ReplyKeyboardMarkup keyboard = new ReplyKeyboardMarkup();
                keyboard.setResizeKeyboard(true);

                KeyboardRow row1 = new KeyboardRow();
                row1.add("💰 Maosh kiritish");
                row1.add("➕ Xarajat qo‘shish");

                KeyboardRow row2 = new KeyboardRow();
                row2.add("📊 Hisobot");

                List<KeyboardRow> rows = new ArrayList<>();
                rows.add(row1);
                rows.add(row2);

                keyboard.setKeyboard(rows);
                message.setReplyMarkup(keyboard);

                send(message);
            }
        }
    }


    private void send(SendMessage message) {
        try {
            execute(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}