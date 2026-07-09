package com.IIA.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long>{

}
