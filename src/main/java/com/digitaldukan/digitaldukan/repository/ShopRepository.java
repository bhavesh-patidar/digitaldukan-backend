package com.digitaldukan.digitaldukan.repository;

import com.digitaldukan.digitaldukan.entity.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopRepository extends JpaRepository<Shop,Long> {
}
