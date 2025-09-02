package com.example.server.Repository;

import com.example.server.Model.VaultItem;
import com.example.server.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VaultItemRepository extends JpaRepository<VaultItem, Long> {

    List<VaultItem> findByOwner(User owner);
}
