class Calculator{
	int add(int num1, int num2){
		return num1+num2;
	}
	
	int multiply(int num1, int num2){
		return num1*num2;
	}
	
	int square(int num1){
		return num1*num1;
	}
}

public class Q5{
	public static void main(String[] args){
		
		Calculator C  = new Calculator();
		
		int q1=C.square(C.add(C.multiply(3,4),C.multiply(5,7)));
		int q2=C.add(C.square(C.add(4,7)),C.square(C.add(8,3)));
		
		System.out.println("Expression 1 : " + q1);
		System.out.println("Expression 2 : " + q2);
	}
}
	