package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Laptop {
	
	private String name;
	
	private String brand;
	
	OperatingSystem os;
	
	
	/*public Laptop(OperatingSystem os) {
		super();
		this.os = os;
	}*/
	

	public Laptop(@Value("${laptop.name}") String name, @Value("${laptop.brand}")String brand, OperatingSystem os) {
		super();
		this.name = name;
		this.brand = brand;
		this.os = os;
	}



	public void displayDetail() {
		System.out.println("Laptop Name: " + name);
		System.out.println("Laptop Brand: " + brand);
		os.displayDetails();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public OperatingSystem getOs() {
		return os;
	}

	public void setOs(OperatingSystem os) {
		this.os = os;
	}
	
	
	
}
