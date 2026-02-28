package com.calculation;

import java.util.Scanner;

public class CalculatorRunner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter Number1: ");
		int number1 = scanner.nextInt();
		
		System.out.print("Enter Number2: ");
		int number2 = scanner.nextInt();
		
		System.out.println("Select Option: ");
		System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.print("Enter your choice (1-4): ");
        
        int choice = scanner.nextInt();
        
        switch(choice) {
        case 1:
        	System.out.printf("Result is - %d+%d=%d",number1,number2,number1+number2).println();  
        	break;
        case 2:
        	System.out.printf("Result is - %d-%d=%d",number1,number2,number1-number2).println();
        	break;
        case 3:
        	System.out.printf("Result is - %d*%d=%d",number1,number2,number1*number2).println(); 
        	break;
        case 4:
        	System.out.printf("Result is - %d/%d=%d",number1,number2,number1/number2).println(); 
        	break;
        }

	}

}
