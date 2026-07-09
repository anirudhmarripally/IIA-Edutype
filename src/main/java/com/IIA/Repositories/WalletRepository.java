package com.IIA.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.Wallet;

public interface WalletRepository extends JpaRepository<Wallet, Long>{

	Optional<Wallet> findByUser_Id(Long userId);

}
