package com.itinerarytravel.repository;

import com.itinerarytravel.model.AuditLog;
import com.itinerarytravel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository
        extends JpaRepository<AuditLog,Long> {

    List<AuditLog> findByUser(
            User user);

}