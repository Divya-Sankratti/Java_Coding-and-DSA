package calculatorProgram;
import java.util.*;


public class Mani20 {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		// CALCULATOR PROGRAM
		Scanner scanner=new Scanner(System.in);
		
		double num1;
		double num2;
		char operator;
		
		double result=0;
		
		System.out.print("Enter a num1 :");
		num1=scanner.nextDouble();
		
		System.out.print("Enter the operator for calculate num1 and num2 :(+,-,*,/,%,^) :");
		operator=scanner.next().charAt(0);

		
		System.out.print("Enter a num2 :");
		num2=scanner.nextDouble();
		
		switch(operator) {
		case '+' -> result = num1 + num2 ;
		case '-' -> result = num1 - num2 ;
		case '*' -> result = num1 * num2 ;
		case '/' -> result = num1 / num2 ;
		case '%' -> result =  num1 % num2 ;
		case '^' -> result =  Math.pow(num1,num2) ;
		
		default -> System.out.println("Invalid Operator");
	}
		System.out.println(result);
		
		scanner.close();
		
	}

}
