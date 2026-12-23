package com.nitin.orderbooking.monolithic.repository;

import com.nitin.orderbooking.monolithic.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("""
    SELECT o FROM Order o
    JOIN FETCH o.user
    WHERE o.user.id = :userId
""")
    List<Order> findOrdersWithUserByUserId(@Param("userId") Long userId);
}
