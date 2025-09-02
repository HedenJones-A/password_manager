package com.example.server.Controller;

import com.example.server.dto.VaultItemDTO;

import com.example.server.Model.User;
import com.example.server.Model.VaultItem;
import com.example.server.Repository.UserRepository;
import com.example.server.Repository.VaultItemRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vault")
public class VaultController {

    private final VaultItemRepository vaultRepo;
    private final UserRepository userRepo;

    public VaultController(VaultItemRepository vaultRepo, UserRepository userRepo) {
        this.vaultRepo = vaultRepo;
        this.userRepo = userRepo;
    }

    // For demo: pass username in request param (since no JWT/session)
    private User getUser(String username) {
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping("/{username}")
    public List<VaultItem> list(@PathVariable String username) {
        return vaultRepo.findByOwner(getUser(username));
    }

    @PostMapping("/{username}")
    public VaultItem create(@PathVariable String username, @RequestBody VaultItemDTO dto) {
        VaultItem item = new VaultItem();
        item.setTitle(dto.title);
        item.setUsername(dto.username);
        item.setPasswordEnc(dto.password); // for now plain, later encrypt
        item.setUrl(dto.url);
        item.setNotes(dto.notes);
        item.setOwner(getUser(username));
        return vaultRepo.save(item);
    }

    @PutMapping("/{username}/{id}")
    public ResponseEntity<VaultItem> update(@PathVariable String username,
                                            @PathVariable Long id,
                                            @RequestBody VaultItemDTO dto) {
        VaultItem item = vaultRepo.findById(id).orElseThrow();
        if (!item.getOwner().getUsername().equals(username)) {
            return ResponseEntity.status(403).build();
        }
        item.setTitle(dto.title);
        item.setUsername(dto.username);
        item.setPasswordEnc(dto.password);
        item.setUrl(dto.url);
        item.setNotes(dto.notes);
        return ResponseEntity.ok(vaultRepo.save(item));
    }

    @DeleteMapping("/{username}/{id}")
    public ResponseEntity<Void> delete(@PathVariable String username, @PathVariable Long id) {
        VaultItem item = vaultRepo.findById(id).orElseThrow();
        if (!item.getOwner().getUsername().equals(username)) {
            return ResponseEntity.status(403).build();
        }
        vaultRepo.delete(item);
        return ResponseEntity.noContent().build();
    }
}