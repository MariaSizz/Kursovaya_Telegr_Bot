package org.skypro.telegram_bot.repository;

import org.skypro.telegram_bot.entity.NotificationTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationTaskRepository extends JpaRepository<NotificationTask, Long> {

    @Query(value = "SELECT * FROM notification_task task " +
            "WHERE DATE_TRUNC('minute', task.sent_at) = DATE_TRUNC('minute', CAST(:currentTime AS timestamp))",
            nativeQuery = true)
    public List<NotificationTask> getCurrentTasks(@Param("currentTime") LocalDateTime currentTime);
}
