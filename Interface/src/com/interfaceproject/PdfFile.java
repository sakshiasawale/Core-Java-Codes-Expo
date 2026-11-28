package com.interfaceproject;

public class PdfFile implements FileOperation{

	@Override
	public void readFile() {
		System.out.println("Reading Pdf File");
	}

	@Override
	public void writeFile() {
		System.out.println("Writing Pdf File");
		
	}

	@Override
	public void deleteFile() {
		System.out.println("Deleting Pdf File");
		
	}

}
