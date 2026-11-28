package com.interfaceproject;

public class MainClass {

	public static void main(String[] args) {
		FileOperation op;
		System.out.println("...Txt File...");
		op = new TxtFile();
		op.readFile();
		op.writeFile();
		op.deleteFile();
		System.out.println();
		
		op = new PdfFile();
		System.out.println("....Pdf File...");
		op.readFile();
		op.writeFile();
		op.deleteFile();
		
		op = new CSVFile();
		System.out.println("...CSV File...");
		op.readFile();
		op.writeFile();
		op.deleteFile();
	}
}
