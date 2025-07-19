package org.skypro.telegram_bot.listener;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.UpdatesListener;
import com.pengrad.telegrambot.model.Update;
import jakarta.annotation.PostConstruct;
import org.skypro.telegram_bot.entity.NotificationTask;
import org.skypro.telegram_bot.repository.NotificationTaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class TelegramBotUpdatesListener implements UpdatesListener {

    private Logger logger = LoggerFactory.getLogger(TelegramBotUpdatesListener.class);

    @Autowired
    private TelegramBot telegramBot;
    @Autowired
    private NotificationTaskRepository repository;
    @PostConstruct
    public void init() {
        telegramBot.setUpdatesListener(this);
    }
    //01.01.2022 20:00 Сделать домашнюю работу
    @Override
    public int process(List<Update> updates) {
        updates.forEach(update -> {
            if (update.message().text() == null) {
            } else {logger.info("Processing update: {}", update);
            // Process your updates here
            final Pattern pattern = Pattern.compile("(\\d{2}\\.\\d{2}\\.\\d{4}\\s\\d{2}:\\d{2})(\\s+)(.+)");
            final Matcher matcher = pattern.matcher(update.message().text());
            if (matcher.find()) {
                NotificationTask task = new NotificationTask();
                final String date = matcher.group(1);
                final String message = matcher.group(3);
                task.setChatId(update.message().chat().id());
                task.setMessage(message);
                task.setSentAt(LocalDateTime.parse(date, DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")));
                logger.info("Was invoked method for create notificationTask");
                repository.save(task);
            }
            }
        });
        return UpdatesListener.CONFIRMED_UPDATES_ALL;
    }
    private void scheduler(){

    }
}
