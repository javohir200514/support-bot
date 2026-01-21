package org.example;

import org.example.dtos.UserState;
import org.example.entity.UserEntity;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;


@Service
public class SupportBot extends TelegramLongPollingBot {

    private static final Long ADMIN_CHAT_ID = 6239245014L;
    @Autowired
    private UserRepository userRepository;

    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText())
            return;

        Long chatId = update.getMessage().getChatId();
        String text = update.getMessage().getText();


        if (text.equals("/start")) {
            SendMessage msg = new SendMessage();
            msg.setChatId(chatId.toString());
            msg.setText("Assalomu alaykum 👋\nIltimos, ismingizni kiriting:");
            send(msg);

            UserState.states.put(chatId, "WAIT_NAME");
            return;
        }

        String state = UserState.states.get(chatId);

        if (state != null) {
            UserEntity userEntity = new UserEntity();

            switch (state) {
                case "WAIT_NAME" -> {
                    userEntity.setFirstName(text);
                    SendMessage msg = new SendMessage();
                    msg.setChatId(chatId.toString());
                    msg.setText("Endi familiyangizni kiriting:");
                    send(msg);

                    UserState.states.put(chatId, "WAIT_SURNAME");
                    return;
                }
                case "WAIT_SURNAME" -> {
                    userEntity.setLastName(text);
                    SendMessage msg = new SendMessage();
                    msg.setChatId(chatId.toString());
                    msg.setText("Telefon raqamingizni kiriting (+998901234567 shaklida):");
                    send(msg);

                    UserState.states.put(chatId, "WAIT_PHONE");
                    return;
                }
                case "WAIT_PHONE" -> {
                    userEntity.setPhoneNumber(text);

                    SendMessage msg = new SendMessage();
                    msg.setChatId(chatId.toString());
                    msg.setText("✅ Ma’lumotlar qabul qilindi, tez orada admin javob beradi.");
                    send(msg);

                    SendMessage toAdmin = new SendMessage();
                    toAdmin.setChatId(ADMIN_CHAT_ID.toString());
                    toAdmin.setText(
                            "📩 Yangi foydalanuvchi\n" +
                                    "👤 Ismi: " + userEntity.getFirstName() + "\n" +
                                    "👤 Familiyasi: " + userEntity.getLastName() + "\n" +
                                    "📞 Telefon: " + userEntity.getPhoneNumber() + "\n" +
                                    "User ID: " + chatId
                    );
                    send(toAdmin);

                    UserState.states.put(chatId, "DONE");

                    userRepository.save(userEntity);
                    return;
                }
            }
        }
    }

//
    private void send(SendMessage message) {
        try {
            execute(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public String getBotUsername() {
        return "my_first_javohir_bot";
    }

    @Override
    public String getBotToken() {
        return "8533757430:AAHFzvp588TYWZflB_4-7EOM0aDkniHUv80";
    }
}
