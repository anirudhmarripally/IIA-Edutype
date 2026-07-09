package com.IIA.UtilSecurity;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.IIA.Helper.EnumCollections.SubscriptionStatus;
import com.IIA.Models.AdminUser;
import com.IIA.Models.VendorEnquiry;
import com.IIA.Models.VendorSubscription;
import com.IIA.Repositories.AdminUserRepository;
import com.IIA.Repositories.VendorEnquiryRepository;
import com.IIA.Repositories.VendorSubscriptionRepository;




@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private VendorEnquiryRepository vendorEnquiryRepo;
    @Autowired
    private AdminUserRepository adminUserRepo;
    
    @Autowired
    private VendorSubscriptionRepository vendorSubscriptionRepo;

//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        VendorEnquiry vendorEnquiry = vendorEnquiryRepo.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
//
//        return new CustomUserDetails(vendorEnquiry);
//    }
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        Optional<VendorEnquiry> vendor = vendorEnquiryRepo.findByUsername(username);
//        if (vendor.isPresent()) {
//            return new CustomUserDetails(vendor.get()); // handled by CustomUserDetails
//        }
//
//        Optional<AdminUser> admin = adminUserRepo.findByUsername(username);
//        if (admin.isPresent()) {
//            return admin.get(); // direct return of AdminUser (which implements UserDetails)
//        }
//
//        throw new UsernameNotFoundException("User not found with username: " + username);
//    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<VendorEnquiry> vendorOpt = vendorEnquiryRepo.findByUsername(username);
        
        if (vendorOpt.isPresent()) {
            VendorEnquiry user = vendorOpt.get();

            // Check if the user is a Vendor (vendorId == parentId)
            boolean isVendor = user.getVendorId().equals(user.getParentId());

            if (isVendor) {
                Optional<VendorSubscription> subscriptionOpt =
                        vendorSubscriptionRepo.findTopByVendorEnquiryVendorIdOrderByStartDateDesc(user.getVendorId());

                if (subscriptionOpt.isPresent()) {
                    VendorSubscription subscription = subscriptionOpt.get();

                    if (subscription.getStatus() == SubscriptionStatus.PAUSED) {
                        throw new DisabledException("Your subscription is paused. Please resume it to log in.");
                    }
                } else {
                    throw new DisabledException("No active subscription found. Please subscribe to log in.");
                }
            }

            return new CustomUserDetails(user); // Works for both vendor and employee
        }

        // Check if it's an admin user
        Optional<AdminUser> admin = adminUserRepo.findByUsername(username);
        if (admin.isPresent()) {
            return admin.get(); // Must implement UserDetails
        }

        throw new UsernameNotFoundException("User not found with username: " + username);
    }






}