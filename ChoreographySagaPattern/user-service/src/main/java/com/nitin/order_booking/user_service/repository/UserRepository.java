package com.nitin.order_booking.user_service.repository;

import com.nitin.order_booking.user_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    Optional<User> findById(String userId);

    List<User> findAll();

    void deleteById(String userId);
}
