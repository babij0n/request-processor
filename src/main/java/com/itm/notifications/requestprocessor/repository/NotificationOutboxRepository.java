package com.itm.notifications.requestprocessor.repository;

import com.itm.notifications.requestprocessor.entity.NotificationOutboxEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface NotificationOutboxRepository extends JpaRepository<NotificationOutboxEntity, UUID> {

    @Query(value = """
            SELECT * FROM notification_outbox
            WHERE sent=FALSE
            ORDER BY created_at ASC
            LIMIT :limit
            FOR UPDATE SKIP LOCKED
            """, nativeQuery = true)
    List<NotificationOutboxEntity> lockNextBatch(@Param("limit") int limit);

    @Modifying
    @Query(value = """
            UPDATE notification_outbox
            SET sent = TRUE
            WHERE id = :id AND sent = FALSE
            """, nativeQuery = true)
    int markSent(@Param("id") UUID id);

    @Modifying
    @Query(value = """
            UPDATE notification_outbox
            SET attempt = attempt + 1
            WHERE id = :id AND sent = FALSE
            """, nativeQuery = true)
    int incrementAttempt(@Param("id") UUID id);
}
