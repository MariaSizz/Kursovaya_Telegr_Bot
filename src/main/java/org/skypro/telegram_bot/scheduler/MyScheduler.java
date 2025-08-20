package org.skypro.telegram_bot.scheduler;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import com.pengrad.telegrambot.response.SendResponse;
import org.skypro.telegram_bot.entity.NotificationTask;
import org.skypro.telegram_bot.repository.NotificationTaskRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class MyScheduler {
    private static final Logger logger = LoggerFactory.getLogger(MyScheduler.class);
    @Autowired
    private NotificationTaskRepository repository;
    @Autowired
    private TelegramBot bot;

    @Scheduled(fixedRate = 60000)
    public void myScheduledTask() {
        final List<NotificationTask> currentTasks = repository.getCurrentTasks(LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES));
        if (!currentTasks.isEmpty()) {
            for (NotificationTask task : currentTasks) {
                SendMessage message = new SendMessage(task.getChatId(), task.getMessage());
                final SendResponse execute = bot.execute(message);
                if (execute.isOk()) {
                    logger.info("Message send successfully");
                } else logger.info(execute.errorCode() + "");
            }
        }
    }
}
