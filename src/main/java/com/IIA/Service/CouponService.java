package com.IIA.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IIA.Repositories.CouponRepository;

@Service
public class CouponService {
	
	@Autowired
	private CouponRepository couponRepository;

}
