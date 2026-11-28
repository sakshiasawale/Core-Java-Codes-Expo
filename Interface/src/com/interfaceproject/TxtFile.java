package com.interfaceproject;

public class TxtFile implements FileOperation {

	@Override
	public void readFile() {
		System.out.println("Reading Txt File");
		
	}

	@Override
	public void writeFile() {
		System.out.println("Writing Txt File");
	}

	@Override
	public void deleteFile() {
		System.out.println("Deleting Txt File");
		
	}

}
