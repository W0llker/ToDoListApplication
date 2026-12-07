package org.example.repository;

import org.example.entity.User;
import org.example.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmailIgnoreCase(String email);

    @Modifying
    @Query("UPDATE User SET role=:role WHERE id=:id")
    void updateUserRole(int id, UserRole role);

    List<User> findAllByRoleInOrderById(Iterable<UserRole> roles);
}
