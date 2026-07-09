package com.IIA.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.IIA.Models.AdminUser;
import com.IIA.Service.AdminUserService;

@CrossOrigin
@RestController
@RequestMapping("/super-admin")
public class AdminUserController {
	 @Autowired
	    private AdminUserService adminUserService;

	    @PostMapping("/register")
	    public ResponseEntity<AdminUser> registerAdmin(@RequestBody AdminUser adminUser) {
	        AdminUser savedUser = adminUserService.saveAdmin(adminUser);
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
	    }

	    @GetMapping("/all")
	    public ResponseEntity<List<AdminUser>> getAllAdmins() {
	        return ResponseEntity.ok(adminUserService.getAllAdmins());
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<AdminUser> getAdminById(@PathVariable Long id) {
	        return adminUserService.getAdminById(id)
	            .map(ResponseEntity::ok)
	            .orElse(ResponseEntity.notFound().build());
	    }
	    @PutMapping("/update/{id}")
	    public ResponseEntity<?> updateAdmin(@PathVariable Long id, @RequestBody AdminUser adminUser){
	    	AdminUser user = adminUserService.updateAdmin(id,adminUser);
	    	return ResponseEntity.ok(user);
	    }
	    @DeleteMapping("/delete/{id}")
	    public ResponseEntity<?> deleteAdminById(@PathVariable Long id){
	    	 adminUserService.deleteAdminById(id);
	    	 return ResponseEntity.noContent().build();
	    }
}
