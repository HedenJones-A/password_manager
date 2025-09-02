package com.example.server.Service;

// TODO: Update the import below to match the actual package of the User class
// Example: import com.example.server.entity.User;
import com.example.server.Model.User;
import com.example.server.Model.VaultItem;
import com.example.server.Repository.UserRepository;
import com.example.server.Repository.VaultItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VaultService {

    private final VaultItemRepository vaultRepo;
    private final UserRepository userRepo;

    public VaultService(VaultItemRepository vaultRepo, UserRepository userRepo) {
        this.vaultRepo = vaultRepo;
        this.userRepo = userRepo;
    }

    public List<VaultItem> listItems(String username) {
        User user = userRepo.findByUsername(username).orElseThrow();
        return vaultRepo.findByOwner(user);
    }

    public VaultItem addItem(String username, VaultItem item) {
        User user = userRepo.findByUsername(username).orElseThrow();
        item.setOwner(user);
        return vaultRepo.save(item);
    }
    public VaultItem updateItem(String username, Long id, VaultItem updated) {
        VaultItem item = vaultRepo.findById(id).orElseThrow();
        if (!item.getOwner().getUsername().equals(username)) throw new RuntimeException("Forbidden");
        item.setTitle(updated.getTitle());
        item.setUsername(updated.getUsername());
        item.setPasswordEnc(updated.getPasswordEnc());
        item.setUrl(updated.getUrl());
        item.setNotes(updated.getNotes());
        return vaultRepo.save(item);
    }
    public void deleteItem(String username, Long id) {
        VaultItem item = vaultRepo.findById(id).orElseThrow();
        if (!item.getOwner().getUsername().equals(username)) throw new RuntimeException("Forbidden");
        vaultRepo.delete(item);
    }
}
