package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{

	

	List<Address> findAllByUser_Id(Long userId);

}
