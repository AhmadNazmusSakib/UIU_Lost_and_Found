package com.university.lostandfound.service;

import com.university.lostandfound.entity.Item;
import com.university.lostandfound.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Item Service — business logic layer.
 *
 * KEY CONCEPT:
 *   - Public visitors see only APPROVED items (approved = true)
 *   - Admin sees ALL items (approved = true AND false/pending)
 *   - Admin can approve or delete items
 */
@Service
public class ItemService {

    private final ItemRepository itemRepository;

    @Autowired
    public ItemService(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    // -------------------------------------------------------
    // GET ITEMS FOR PUBLIC (only approved) — optional search query
    // -------------------------------------------------------
    public List<Item> getPublicItems(String statusFilter) {
        return getPublicItems(statusFilter, null);
    }

    public List<Item> getPublicItems(String statusFilter, String query) {
        List<Item> items;
        if (statusFilter != null && !statusFilter.trim().isEmpty()) {
            items = itemRepository.findByApprovedTrueAndCollectedFalseAndStatusOrderByCreatedAtDesc(statusFilter.toUpperCase());
        } else {
            items = itemRepository.findByApprovedTrueAndCollectedFalseOrderByCreatedAtDesc();
        }
        if (query != null && !query.trim().isEmpty()) {
            String lower = query.toLowerCase();
            items = items.stream()
                    .filter(i -> i.getTitle().toLowerCase().contains(lower) || i.getDescription().toLowerCase().contains(lower))
                    .toList();
        }
        return items;
    }
    


    // -------------------------------------------------------
    // GET ALL ITEMS FOR ADMIN (approved + pending)
    // -------------------------------------------------------
    public List<Item> getAdminItems(String statusFilter) {
        if (statusFilter != null && !statusFilter.trim().isEmpty()) {
            return itemRepository.findByStatusOrderByCreatedAtDesc(statusFilter.toUpperCase());
        }
        return itemRepository.findAllByOrderByCreatedAtDesc();
    }

    // -------------------------------------------------------
    // GET SINGLE ITEM BY ID
    // -------------------------------------------------------
    public Optional<Item> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    // -------------------------------------------------------
    // SAVE (Create) ITEM — always starts as pending (approved=false)
    // -------------------------------------------------------
    public Item saveItem(Item item) {
        return saveItem(item, null);
    }

    public Item saveItem(Item item, String username) {
        item.setApproved(false); // always pending until admin approves
        item.setReportedBy(username);
        return itemRepository.save(item);
    }

    // -------------------------------------------------------
    // APPROVE ITEM (Admin only)
    // -------------------------------------------------------
    public void approveItem(Long id) {
        itemRepository.findById(id).ifPresent(item -> {
            item.setApproved(true);
            itemRepository.save(item);
        });
    }

    // -------------------------------------------------------
    // MARK ITEM AS COLLECTED (Admin action)
    // -------------------------------------------------------
    public void markCollected(Long id) {
        itemRepository.findById(id).ifPresent(item -> {
            item.setCollected(true);
            itemRepository.save(item);
        });
    }

    // -------------------------------------------------------
    // DELETE ITEM (Admin only)
    // -------------------------------------------------------
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }

    public long countAllApproved() { return itemRepository.countByApprovedTrue(); }
    public long countPending()      { return itemRepository.countByApprovedFalse(); }
    public long countLost()         { return itemRepository.countByStatus("LOST");  }
    public long countFound()        { return itemRepository.countByStatus("FOUND"); }

    // -------------------------------------------------------
    // USER DASHBOARD QUERIES
    // -------------------------------------------------------
    public List<Item> getUserItems(String username, String statusFilter) {
        if (statusFilter != null && !statusFilter.trim().isEmpty()) {
            return itemRepository.findByReportedByAndStatusOrderByCreatedAtDesc(username, statusFilter.toUpperCase());
        }
        return itemRepository.findByReportedByOrderByCreatedAtDesc(username);
    }

    public long countUserItems(String username) {
        return itemRepository.countByReportedBy(username);
    }

    public long countUserItemsByStatus(String username, String status) {
        return itemRepository.countByReportedByAndStatus(username, status.toUpperCase());
    }
}
