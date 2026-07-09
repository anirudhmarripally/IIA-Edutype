package com.IIA.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IIA.Models.OrderTicket;

public interface OrderTicketRepository extends JpaRepository<OrderTicket, Long>{

	List<OrderTicket> findByUserId(Long userId);

	List<OrderTicket> findByCourseRegister_Id(Long orderId);

}
