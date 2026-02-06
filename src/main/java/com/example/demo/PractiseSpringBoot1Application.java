package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PractiseSpringBoot1Application {

	public static void main(String[] args) {
		ApplicationContext ioc = SpringApplication.run(PractiseSpringBoot1Application.class, args);
		
		Laptop laptop = ioc.getBean(Laptop.class);
		OperatingSystem os = ioc.getBean(OperatingSystem.class);
		
		
		/*os.setName("Windows");
		os.setVersion("5.46");
		
		laptop.setName("VivoBook");
		laptop.setBrand("Asus");*/
		
		laptop.displayDetail();
	}

}
