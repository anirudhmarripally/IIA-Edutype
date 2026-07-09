package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Helper.EnumCollections.CourseRegistrationStatus;
import com.IIA.Helper.EnumCollections.OrderStatus;
import com.IIA.Helper.EnumCollections.PaymentMode;
import com.IIA.Helper.EnumCollections.PaymentStatus;
import com.IIA.Helper.EnumCollections.WalletBalanceType;
import com.IIA.Models.CourseRegister;
import com.IIA.Service.CourseRegisterService;

@RestController
@RequestMapping("/order")
public class CourseRegisterController {
	
	@Autowired
	private CourseRegisterService courseRegisterService;

	@PostMapping("/register")
	public ResponseEntity<CourseRegister> placeOrder(
	    @RequestParam Long userId,
	    @RequestParam PaymentMode paymentMode,
	    @RequestParam(required = false) WalletBalanceType walletType // only required for WALLET
	) {
	    CourseRegister reg = courseRegisterService.placeOrderFromCart(userId, paymentMode, walletType);
	    return ResponseEntity.ok(reg);
	}
//	@PostMapping("/buyNow")
//	public ResponseEntity<CourseRegister> buyNow(
//	    @RequestParam Long userId,
//	    @RequestParam Long courseId,
//	    @RequestParam PaymentMode paymentMode,
//	    @RequestParam(required = false) WalletBalanceType walletBalanceType
//	) {
//	    CourseRegister reg = courseRegisterService.buyNow(userId, courseId, paymentMode, walletBalanceType);
//	    return ResponseEntity.ok(reg);
//	}


	@GetMapping("/user/{userId}")
    public ResponseEntity<List<CourseRegister>> getAll(@PathVariable Long userId) {
        return ResponseEntity.ok(courseRegisterService.getRegistrations(userId));
    }
	@GetMapping("/{id}")
	public ResponseEntity<?> getRegisterdById(@PathVariable Long id) {
		CourseRegister courseRegister = courseRegisterService.getRegisterdById(id);
		return ResponseEntity.ok(courseRegister);
	}
	@GetMapping("/vendor/{vendorId}")
	public ResponseEntity<?> getAllRegisteredForVendor(@PathVariable Long vendorId) {
		List<CourseRegister> courseRegister = courseRegisterService.getAllRegisteredForVendor(vendorId);
		return ResponseEntity.ok(courseRegister);
	}
	@GetMapping("/all")
	public ResponseEntity<?> getAllOrder() {
		List<CourseRegister> courseRegisters = courseRegisterService.getAllOrder();
		return ResponseEntity.ok(courseRegisters);
	}
	@PutMapping("/{id}")
    public ResponseEntity<CourseRegister> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam(required = false) CourseRegistrationStatus status,
            @RequestParam(required = false) PaymentStatus paymentStatus,
            @RequestParam(required = false) OrderStatus orderStatus
    ) {
        CourseRegister updated = courseRegisterService.updateOrderStatus(id, status, paymentStatus,orderStatus);
        return ResponseEntity.ok(updated);
    }
	@DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        courseRegisterService.deleteOrder(id);
        return ResponseEntity.noContent().build();
    }
}
