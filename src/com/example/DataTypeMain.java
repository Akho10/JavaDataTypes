package com.example;

public class DataTypeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		byte b = 125;
		short s= 3200;
		int age = 18;
		long l = 45323442542L;
		float f= 450.5F;
		double number = 123.4;
		char initial = 'A';
		boolean isFun = true;
		String name = "Akhona";
		
		System.out.println("\n===Data Types===");
		System.out.println("byte:"+b);
		System.out.println("short:"+s);
		System.out.println("int:"+age);
		System.out.println("long:"+l);
		System.out.println("float:"+f);
		System.out.println("double:"+number);
		System.out.println("char:"+initial);
		System.out.println("boolean:"+isFun);
		System.out.println("String:"+name);
		
		System.out.println("\n===User-Defined===");
		Student student = new Student("Phungula");
		System.out.println("Student surname is"+ student.getSurname());
		
		//Conversion char to int
		System.out.println("===CONVERSION AND CASTING===");
		char myChar = 'L';
		int convertedChar = myChar;
		System.out.println("Value of c is "+convertedChar);
		
		//casting - double to int
		double mark = 40.7;
		int convertedMark = (int) mark;
		Integer boxMark = convertedMark; //auto-boxing
		System.out.println("Value of i is"+ boxMark+ " of type "+ boxMark.getClass().getSimpleName());
		
		

	}

}
