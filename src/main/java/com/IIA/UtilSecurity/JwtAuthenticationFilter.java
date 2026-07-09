package com.IIA.UtilSecurity;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.IIA.Models.AdminUser;
import com.IIA.Models.VendorEnquiry;
import com.IIA.Repositories.VendorEnquiryRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private VendorEnquiryRepository vendorEnquiryRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            try {
                String username = jwtTokenProvider.extractUsername(token);

                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                    if (!jwtTokenProvider.validateToken(token, userDetails)) {
                        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired token");
                        return;
                    }

                    // ✅ Admin path
                    if (userDetails instanceof AdminUser admin) {
                        String role = (admin.getParentId() == null) ? "ROLE_SUPER_DUPER_ADMIN" : "ROLE_SUPER_ADMIN";

                        UsernamePasswordAuthenticationToken auth =
                                new UsernamePasswordAuthenticationToken(admin, null,
                                        List.of(new SimpleGrantedAuthority(role)));
                        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(auth);
                        filterChain.doFilter(request, response);
                        return;
                    }

                    // ✅ Vendor/Employee path
                    if (userDetails instanceof CustomUserDetails customUser) {
                        String role = customUser.getAuthorities().iterator().next().getAuthority();

                        VendorEnquiry user = customUser.getVendorEnquiry();

                        if ("ROLE_VENDOR".equals(role)) {
                            if (!customUser.isSubscriptionActive()) {
                                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                        "Vendor subscription expired");
                                return;
                            }

                        } else if ("ROLE_EMPLOYEE".equals(role)) {
                            Long parentId = customUser.getParentId();
                            if (parentId == null) {
                                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                        "Missing parent vendor for employee");
                                return;
                            }

                            VendorEnquiry parent = vendorEnquiryRepository.findById(parentId).orElse(null);
                            if (parent == null || parent.getVendorSubscription() == null ||
                                    parent.getVendorSubscription().isExpired()) {
                                response.sendError(HttpServletResponse.SC_FORBIDDEN,
                                        "Employee's parent vendor subscription expired");
                                return;
                            }
                        }

                        UsernamePasswordAuthenticationToken auth =
                                new UsernamePasswordAuthenticationToken(customUser, null, customUser.getAuthorities());
                        auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(auth);
                        filterChain.doFilter(request, response);
                        return;
                    }

                    // ❌ Unrecognized user type
                    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unknown user type");
                    return;
                }

            } catch (Exception ex) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired token");
                return;
            }
        }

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
