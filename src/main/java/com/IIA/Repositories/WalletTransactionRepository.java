package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Helper.EnumCollections.WalletBalanceType;
import com.IIA.Models.WalletTransaction;

public interface WalletTransactionRepository extends JpaRepository<WalletTransaction, Long>{

//	List<WalletTransaction> findByWalletUser_id(Long userId);

	List<WalletTransaction> findByWalletUserId(Long userId);

	List<WalletTransaction> findByBalanceType(WalletBalanceType companyLoaded);

}
