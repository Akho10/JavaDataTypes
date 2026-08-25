package com.example;

public class StudentInterfaceImpl implements StudentInterface{

	
	@Override
	public char assignGrade(double mark) {

		//0 - 29  --D
		//30 -49  --C
		//50 - 79 --B
		//80 - 100 --A
		if(mark >= 80) {
			return 'A';
		}else if(mark >= 50) {
			return 'B';
		}else if(mark >= 30) {
			return 'C';
		}else {
			return 'D';
		}
	}

	@Override
	public boolean hasPassed(double mark) {
		// TODO Auto-generated method stub
		return mark >= 50;
	}

}
