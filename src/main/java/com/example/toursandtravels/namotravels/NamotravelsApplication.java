//package com.example.toursandtravels.namotravels;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.autoconfigure.domain.EntityScan;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
//
//@SpringBootApplication
//
//@ComponentScan(basePackages = "com.example.toursandtravels.namotravels")
//@EnableJpaRepositories(basePackages = "com.example.toursandtravels.namotravels.Repo")
//@EntityScan(basePackages = "com.example.toursandtravels.namotravels.Entity")
//public class NamotravelsApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(NamotravelsApplication.class, args);
//	}
//
//}
package com.example.toursandtravels.namotravels;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication

public class NamotravelsApplication {

	public static void main(String[] args) {
		SpringApplication.run(NamotravelsApplication.class, args);
	}

}
