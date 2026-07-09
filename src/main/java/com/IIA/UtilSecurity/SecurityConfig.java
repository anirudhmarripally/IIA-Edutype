package com.IIA.UtilSecurity;
//
//import java.util.List;
//
//
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.ProviderManager;
//import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//    private final JwtAuthenticationFilter jwtAuthenticationFilter;
//    private final UserDetailsService userDetailsService; // Replaced UserDetailsManager
//    private final SubscriptionFilter subscriptionFilter;
//
//    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter, UserDetailsService userDetailsService,SubscriptionFilter subscriptionFilter) {
//        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
//        this.userDetailsService = userDetailsService;
//        this.subscriptionFilter = subscriptionFilter;
//    }
//
//    @Bean
//    public BCryptPasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public AuthenticationManager authenticationManager() {
//        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
//        authProvider.setUserDetailsService(userDetailsService);
//        authProvider.setPasswordEncoder(passwordEncoder());
//        return new ProviderManager(List.of(authProvider));
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//            .csrf(csrf -> csrf.disable())
//            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//            .authorizeHttpRequests(auth -> auth
//                // Publicly accessible endpoints (Role_Users)
//                .requestMatchers(
//                    "/swagger-ui/**",
//                    "/v3/api-docs/**",
//                    "/swagger-resources/**",
//                    "/webjars/**",
//                    "/api/users/**",
//                    "/api/auth/login",
//                    "/api/auth/reset-password",
//                    "/api/roles/**",
//                    "/api/subscription-plans/**",
//                    "/api/payments/**",
//                    "/subscriptions/**",
//                    "/api/public/**",
//                   "/vendor-enquiries/**",
//                   "/super-admin/**"
//
//                    
//                   
//                ).permitAll()
//                
////                .requestMatchers("/api/admin/**").hasAuthority("ROLE_VENDOR")
////                .requestMatchers("/api/employee/**").hasAuthority("ROLE_EMPLOYEE")
//                // Role_Admin restricted endpoints - Require JWT + Subscription
////                .requestMatchers("/api/admin/**").authenticated()
////                .requestMatchers("/api/auth/**").permitAll()
//                .requestMatchers("/api/admin/**").hasRole("VENDOR")
//                .requestMatchers("/api/vendor/**").hasAnyRole("VENDOR", "EMPLOYEE")
//                .requestMatchers("/admin/**").hasAnyRole("SUPER_ADMIN", "SUPER_DUPER_ADMIN")
//                .anyRequest().authenticated()
//
//            )
//            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
//            .addFilterBefore(subscriptionFilter, JwtAuthenticationFilter.class);
//
//
//        return http.build();
//    }
//}

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final UserDetailsService userDetailsService;
    private final SubscriptionFilter subscriptionFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter,
                          UserDetailsService userDetailsService,
                          SubscriptionFilter subscriptionFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.userDetailsService = userDetailsService;
        this.subscriptionFilter = subscriptionFilter;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return new ProviderManager(List.of(authProvider));
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/swagger-ui/**",
                    "/v3/api-docs/**",
                    "/swagger-resources/**",
                    "/webjars/**",
                    "/api/users/**",
                    "/api/auth/login",
                    "/api/auth/reset-password",
                    "/api/roles/**",
                    "/api/subscription-plans/**",
                    "/api/payments/**",
                    "/subscriptions/**",
                    "/api/public/**",
                    "/vendor-enquiries/**",
                    "/super-admin/**",
                    "/course/add/{vendorId}/category/{categoryId}",
                    "/vendor/{vendorId}",
                    "/vendor/getall",
                    "/vendor/create/{vendorId}",
                    "/team/getbyid/{teamId}",
                    "/team/getall/{vendorId}",
                    "/course/{id}",
                    "/course",
                    "/course/get/{id}",
                    "/course/{id}/download-brochure",
                    "/course/vendor/{vendorId}",
                    "/course-url/{id}",
                    "/course-url/course/{courseId}",
                    "/course-url/all",
                    "/course-testimonial/{id}",
                    "/course-testimonial/course/{courseId}",
                    "/course-testimonial/all",
                    "/course-team/{id}",
                    "/course-team/course/{courseId}",
                    "/course-team/all",
                    "/course-extrafields/{id}",
                    "/course-extrafields/course/{courseId}",
                    "/course-extrafields/all",
                    "/course-curriculum/get/{id}",
                    "/course-curriculum/course/{courseId}",
                    "/course-curriculum/all",
                    "/banner/{id}",
                    "/banner/vendor/{vendorId}",
                    "/banner/all",
                    "/aboutus/{id}",
                    "/aboutus/vendor/{vendorId}",
                    "/aboutus/alls",
                    "/cart/**",
                    "/order/**",
                    "/address/**",
                    "/course/all",
                    "/wishlist/**",
                    "/wallet/**",
                    "/api/payments/**",
                    "/speaker/**",
                    "/trainer/**",
                    "/course/category/{categoryId}",
                    "/category/all",
                    "/tickets/**",
                    "/curriculum/**",
                    "/who-to-attend/{id}",
                    "/who-to-attend/course/{courseId}",
                    "/who-to-attend/all",
                    "/gain/{id}",
                    "/gain/course/{courseId}",
                    "/gain/all",
                    "/curriculum/{id}",
                    "/curriculum/course/{courseId}",
                    "/curriculum/all",
                    "/curriculum/sub-curriculum/{id}",
                    "/curriculum/sub-curriculum/course/{courseId}",
                    "/wallet/user/transactions",
                    "/wallet/all",
                    "/why-to-attend/{id}",
                    "/why-to-attend/course/{courseId}",
                    "/why-to-attend/all",
                    "/enquiry/**",
                    "/who-to-attend/{id}",
                    "/who-to-attend/course/{courseId}",
                    "/who-to-attend/all",
                    "/software-tools-course/{id}",
                    "/software-tools-course/all",
                    "/software-tools-course/course/{courseId}",
                    "/gallery/all",
                    "/gallery/{id}",
                    "/admin-banner/all",
                    "/admin-banner/{id}",
                    "/admin-team/{id}",
                    "/admin-team/all",
                    "/certificate/user/{userId}/certificates",
                    "/wallet/user/transactions/{userId}",
                    "vendor/**",
                    "/api/payments/**",
                    "/feedback/**",
                    "/walk-in/**"
                  
                ).permitAll()
                
                .requestMatchers("/api/admin/**").hasRole("VENDOR")
                .requestMatchers("/api/vendor/**").hasAnyRole("VENDOR", "EMPLOYEE")
                .requestMatchers("/admin/**").hasAnyRole("SUPER_ADMIN", "SUPER_DUPER_ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
            .addFilterBefore(subscriptionFilter, JwtAuthenticationFilter.class);

        return http.build();
    }
}
