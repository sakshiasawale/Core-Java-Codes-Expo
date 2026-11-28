package com.interfaceproject;

public class CSVFile implements FileOperation {

	@Override
	public void readFile() {
		System.out.println("Reading CSV File");
		
	}

	@Override
	public void writeFile() {
		System.out.println("Writing CSV File");
		
	}

	@Override
	public void deleteFile() {
		System.out.println("Deleting CSV File");
	}

}
