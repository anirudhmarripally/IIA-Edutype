package com.IIA.UtilSecurity;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.IIA.Models.AdminUser;
import com.IIA.Models.VendorEnquiry;
import com.IIA.Models.VendorEnquiry.RoleEnum;
import com.IIA.Repositories.VendorEnquiryRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SubscriptionFilter extends OncePerRequestFilter {

    @Autowired
    private VendorEnquiryRepository vendorEnquiryRepo;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    
    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String token = jwtTokenProvider.resolveToken(request);

        if (token != null && jwtTokenProvider.validateToken(token)) {
            String username = jwtTokenProvider.getUsername(token);

            try {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                if (userDetails instanceof AdminUser) {
                    // Super admin, no subscription check needed
                    filterChain.doFilter(request, response);
                    return;
                }

                if (userDetails instanceof CustomUserDetails customUser) {
                    VendorEnquiry user = customUser.getVendorEnquiry();

                    if (user.getRole() == RoleEnum.EMPLOYEE) {
                        VendorEnquiry parentVendor = vendorEnquiryRepo.findById(user.getParentId()).orElse(null);

                        if (parentVendor == null || parentVendor.getVendorSubscription() == null
                                || parentVendor.getVendorSubscription().isExpired()) {
                            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                    "Subscription expired or missing for employee's parent vendor.");
                            return;
                        }

                    } else if (user.getRole() == RoleEnum.VENDOR) {
                        if (user.getVendorSubscription() == null || user.getVendorSubscription().isExpired()) {
                            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                    "Vendor subscription is missing or expired.");
                            return;
                        }
                    }
                }

            } catch (Exception ex) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Authentication failed: " + ex.getMessage());
                return;
            }
        }

        // Pass request down the filter chain
        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        return path.startsWith("/api/auth/login") ||
               path.startsWith("/swagger-ui") ||
               path.startsWith("/v3/api-docs");
    }

}