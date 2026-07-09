package com.IIA.UtilSecurity;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.IIA.Models.VendorEnquiry;
import com.IIA.Models.VendorEnquiry.RoleEnum;
import com.IIA.Repositories.VendorEnquiryRepository;



public class CustomUserDetails implements UserDetails {

    private final Long id;
    private final String username;
    private final String email;
    private final String password;
    private final boolean enabled;
    private final boolean subscriptionActive;
    private final Long parentId;
    private final Collection<? extends GrantedAuthority> authorities;

    private final VendorEnquiry vendorEnquiry;
    
//    private AdminUser adminUser;

    public CustomUserDetails(VendorEnquiry vendorEnquiry) {
        this.vendorEnquiry = vendorEnquiry;
        this.id = vendorEnquiry.getVendorId();
        this.username = vendorEnquiry.getUsername();
        this.email = vendorEnquiry.getEmail();
        this.password = vendorEnquiry.getPassword();
        this.enabled = vendorEnquiry.isEnabled();
        this.parentId = vendorEnquiry.getParentId();

        this.subscriptionActive = vendorEnquiry.getVendorSubscription() != null &&
                !vendorEnquiry.getVendorSubscription().isExpired();

        this.authorities = Collections.singletonList(
                new SimpleGrantedAuthority("ROLE_" + vendorEnquiry.getRole().name())
        );
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }


    
    
//    @Override
//    public boolean isAccountNonExpired() {
//        // If employee, check parent subscription
//        if (vendorEnquiry.getRole() == RoleEnum.EMPLOYEE && vendorEnquiry.getParentId() != null) {
//            VendorEnquiryRepo repo = ApplicationContextProvider.getBean(VendorEnquiryRepo.class);
//            VendorEnquiry parent = repo.findById(vendorEnquiry.getParentId()).orElse(null);
//            return parent != null && parent.getVendorSubscription() != null &&
//                    !parent.getVendorSubscription().isExpired();
//        }
//
//        return vendorEnquiry.getVendorSubscription() != null &&
//                !vendorEnquiry.getVendorSubscription().isExpired();
//    }
    @Override
    public boolean isAccountNonExpired() {
        // for both VENDOR and EMPLOYEE, check the ultimate subscription
        Long checkId = (getVendorEnquiry().getRole() == RoleEnum.EMPLOYEE)
                       ? getParentId()
                       : getVendorEnquiry().getVendorId();

        VendorEnquiry parent = ApplicationContextProvider
                                  .getBean(VendorEnquiryRepository.class)
                                  .findById(checkId)
                                  .orElse(null);

        return parent != null
            && parent.getVendorSubscription() != null
            && !parent.getVendorSubscription().isExpired();
    }


    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    public Long getParentId() {
        return parentId;
    }

    public boolean isSubscriptionActive() {
        return subscriptionActive;
    }

    public VendorEnquiry getVendorEnquiry() {
        return this.vendorEnquiry;
    }
}
