package org.skypro.telegram_bot.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="notification_task")
public class NotificationTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "chat_id")
    private Long chatId;
    @Column(name = "message")
    private String message;
    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    public NotificationTask(Long id, Long chatId, String message, LocalDateTime sentAt) {

        this.id = id;
        this.chatId = chatId;
        this.message = message;
        this.sentAt = sentAt;
    }

    public NotificationTask() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getChatId() {
        return chatId;
    }

    public void setChatId(Long chatId) {
        this.chatId = chatId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
}
