package com.IIA;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.IIA.UtilSecurity.SecurityConfig;



@SpringBootApplication
@Import(SecurityConfig.class)
@ComponentScan(basePackages = {"com.IIA", "com.IIA.UtilSecurity"})
@EnableScheduling
public class IiaApplication {

	public static void main(String[] args) {
		SpringApplication.run(IiaApplication.class, args);
	}

}
