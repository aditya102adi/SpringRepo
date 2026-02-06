package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class OperatingSystem {
	
	private String name;
	
	private String version;
	
	public OperatingSystem() {
		// TODO Auto-generated constructor stub
	}
	
	public void displayDetails() {
		System.out.println("Name of OS: " + name);
		System.out.println("Version: " + version);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}
	
	
}
