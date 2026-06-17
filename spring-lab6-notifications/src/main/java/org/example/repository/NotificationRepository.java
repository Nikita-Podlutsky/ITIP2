package org.example.repository;

import org.example.model.entity.Notification;
import org.example.model.enums.NotificationChannel;
import org.example.model.enums.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByStatus(NotificationStatus status);

    List<Notification> findByChannel(NotificationChannel channel);

    List<Notification> findByRecipientId(Long recipientId);

    // Часть 6.1 — запрос по статусу И каналу
    List<Notification> findByStatusAndChannel(NotificationStatus status, NotificationChannel channel);

    // Часть 6.2 — сортировка в имени метода
    List<Notification> findByStatusOrderByCreatedAtAsc(NotificationStatus status);

    // Самостоятельное задание: убывающий порядок
    List<Notification> findAllByOrderByCreatedAtDesc();

    // Часть 6.3 — JPQL @Query
    @Query("""
            select n
            from Notification n
            where n.status = :status
              and n.channel = :channel
            """)
    List<Notification> findByStatusAndChannelCustom(
            @Param("status") NotificationStatus status,
            @Param("channel") NotificationChannel channel
    );

    // Часть 6.3 — Native SQL @Query
    @Query(value = """
            select *
            from notifications
            where status = :status
              and channel = :channel
            """, nativeQuery = true)
    List<Notification> findNativeByStatusAndChannel(
            @Param("status") String status,
            @Param("channel") String channel
    );

    // Самостоятельное задание: поиск по recipientId и статусу (JPQL)
    @Query("""
            select n
            from Notification n
            where n.recipient.id = :recipientId
              and n.status = :status
            """)
    List<Notification> findByRecipientIdAndStatus(
            @Param("recipientId") Long recipientId,
            @Param("status") NotificationStatus status
    );
}
