package com.university.lostandfound.repository;

import com.university.lostandfound.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Item Repository — all database queries for the Item table.
 * Spring Data JPA auto-generates the SQL from method names.
 */
@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    // --- PUBLIC QUERIES (approved items only, not collected) ---

    /** All approved and not collected items, newest first — shown to public visitors */
    List<Item> findByApprovedTrueAndCollectedFalseOrderByCreatedAtDesc();

    /** Approved and not collected items filtered by status (LOST/FOUND), newest first */
    List<Item> findByApprovedTrueAndCollectedFalseAndStatusOrderByCreatedAtDesc(String status);

    // Retain existing methods for backward compatibility
    // List<Item> findByApprovedTrueOrderByCreatedAtDesc();
    // List<Item> findByApprovedTrueAndStatusOrderByCreatedAtDesc(String status);

    // Retain existing methods for backward compatibility
    // List<Item> findByApprovedTrueOrderByCreatedAtDesc();
    // List<Item> findByApprovedTrueAndStatusOrderByCreatedAtDesc(String status);

    // --- ADMIN QUERIES (all items regardless of approval) ---

    /** Every item (approved + pending), newest first — admin use */
    List<Item> findAllByOrderByCreatedAtDesc();

    /** Every item filtered by status — admin use */
    List<Item> findByStatusOrderByCreatedAtDesc(String status);

    /** Only pending (unapproved) items — admin dashboard count */
    List<Item> findByApprovedFalse();

    // --- COUNTS ---
    long countByStatus(String status);
    long countByApprovedTrue();
    long countByApprovedFalse();

    // --- USER DASHBOARD QUERIES ---
    List<Item> findByReportedByOrderByCreatedAtDesc(String reportedBy);
    List<Item> findByReportedByAndStatusOrderByCreatedAtDesc(String reportedBy, String status);
    long countByReportedBy(String reportedBy);
    long countByReportedByAndStatus(String reportedBy, String status);
}

