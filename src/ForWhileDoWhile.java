import java.util.Scanner;

public class ForWhileDoWhile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		//Print numbers 1 to 10, then 10 down to 1.
		
		System.out.println("Numbers from 1 to 10");
		for(int i=1;i<=10;i++) {
			System.out.print(i + " ");
		}
		System.out.println("\n\nNumbers from 10 to 1");
		for(int i=10;i>=1;i--) {
			System.out.print(i + " ");
		}
		
		//Print the sum of numbers from 1 to n (n from the user).
	
		System.out.println("\nEnter the number greater than 0: ");
		int number = sc.nextInt();
		int sum = 0;
		if(number <= 0) {
			System.out.println("Invalid entry");
		}
		else {
			for(int i=1;i<=number;i++) {
				sum+=i;
			}	
			System.out.println("Sum is: " +sum);
		}
		
		//Print the multiplication table of a number entered by the user.
	
		System.out.println("Enter the number greater than 0: ");
		int num = sc.nextInt();
		System.out.println("The multiplication table of " + num);
		for(int i=1; i<=10;i++) {
			System.out.println(i + " * " +num + " = " +(i*num));
		}
		
		//Find the factorial of a number.
		System.out.println("Enter the number greater than 0: ");
		int factorialNum = sc.nextInt();
		System.out.println("The factorial of " +factorialNum );
		long factorial = 1;
		if(factorialNum<=0) {
			System.out.println("Invalid entry");
		}
		else {
			for(int i=1; i<=factorialNum; i++) {
				factorial*=i;
			}
			System.out.println(factorial);
		}	
		
		//Print the first n numbers of the Fibonacci series (0, 1, 1, 2, 3, 5, 8...)
		System.out.println("Enter the count of number for the series: ");
		int countNumber = sc.nextInt();
		int previousNumber = 0;
		int currentNumber = 1;
		System.out.println("Fibonacci Series : ");
		for(int i=0; i<countNumber; i++) {
			System.out.print(previousNumber + " ");
			int nextNumber = previousNumber + currentNumber;
			previousNumber = currentNumber;
			currentNumber = nextNumber;
		}
		
		//Check whether a number is prime
		System.out.println("\nEnter the number to check prime or not: ");
		int primeCheck = sc.nextInt();
		boolean isPrime = true;
		if(primeCheck<=1) {
			isPrime = false;
		}
		for(int i=2;i<=Math.sqrt(primeCheck);i++) {//for(int i=2;i<primeCheck;i++)
			if(primeCheck%i == 0) {
				isPrime = false;
				break; 
			}
		} 
		System.out.println(isPrime? "Prime number" : "Not a prime number");
		
		//Reverse a number using % and / in a loop (1234 gives 4321), 
		//then check whether it is a palindrome number
		System.out.println("\nEnter the number greater than 0: ");
		int n = sc.nextInt();
		int originalNum = n;
		int reverse = 0;
		while(n>0) {
			int newNum = n/10;
			int lastDigit = n%10;
			reverse = reverse*10 + lastDigit;
			n = newNum;
		}
		System.out.println("Reverse is : " +reverse);
		if(originalNum==reverse) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}
		
		//Count the digits of a number, and find the sum of its digits.
		System.out.println("Enter the number greater than 0: ");
		int originalNumber = sc.nextInt();
		originalNumber = Math.abs(originalNumber);//get the absolute value of the number
		int count = 0;
		int sumOfDigits = 0;
		do {
			int newNumber = originalNumber/10;
			int lastDigit = originalNumber%10;
			sumOfDigits+=lastDigit;
			count++;
			originalNumber = newNumber;
		}while(originalNumber>0);
		System.out.println("Sum of the digits :" +sumOfDigits);
		System.out.println("Count of the digits :" +count); 
		
		//Print the triangle pattern above, then a number triangle (1 / 1 2 / 1 2 3)
		
		System.out.println("The star triangle : ");
		for(int i=0; i<3; i++) {
			for(int j=0; j<=i; j++) {
				System.out.print("*" + " ");
			}
			System.out.println();
		}
		
		System.out.println("The number triangle : ");
		for(int i=1; i<=3; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
		
		//A do-while menu: show options 1. Add 2. Subtract 3. Exit, 
		//and repeat until the user picks Exit. Use switch inside the loop.
		int option;
		do {
			
			System.out.println("Menu Options:\n 1. Add\n 2. Subtract \n 3. Exit");
			System.out.println("Enter the option: ");
			option = sc.nextInt();

		}while(option!=3);
		
		int optionOne,a,b;
		do {
			System.out.println("Menu Options:\n 1. Add\n 2. Subtract \n 3. Exit");
			System.out.println("Enter the option: ");
			optionOne = sc.nextInt();
			switch(optionOne) {
			case 1: System.out.println("Enter first number");
					a = sc.nextInt();
					System.out.println("Enter second number");
					b = sc.nextInt();
					System.out.println("The sum is: " +(a+b));
					break;
			case 2: System.out.println("Enter first number");
					a = sc.nextInt();
					System.out.println("Enter second number");
					b = sc.nextInt();
					System.out.println("The difference is: " +(a-b));
					break;
			case 3: System.out.println("Bye");
					break;
			default:System.out.println("Invalid entry");
			
			}
		}while(optionOne!=3);
		
		/*
		int i = 1;
		while(i<=3) {
			System.out.println("very good"); //output will be printed infinitely
		}
		
		for(i=1;i<=3;i++);{
			System.out.println("Hi"); //output will be displayed only once as block of statement is not part of for loop
		}*/
		
		//A number menu (do-while + switch) with options: 
		//1. Check even/odd, 2. Check prime, 3. Factorial, 4. Exit. 
		//Validate the inputs.
		
		int inputNumber,choice;
		long factor;
		boolean flag;
		do {
			System.out.println("\n1. Check even/odd, \n2. Check prime, \n3. Factorial, \n4. Exit.");
			System.out.println("Enter the choice: ");
			choice = sc.nextInt();
			switch(choice) {
			case 1: System.out.println("Enter the number to check even/odd");
					inputNumber = sc.nextInt();
					System.out.println(inputNumber%2==0? "Even number" : "Odd number");
					break;
			case 2: System.out.println("Enter the number to check prime");
					inputNumber = sc.nextInt();	
					flag = true;
					if(inputNumber<=1) {
						flag = false;
					}
					for(int i=2;i<=Math.sqrt(inputNumber);i++) {
						if(inputNumber%i==0) {
							flag = false;
							break;
						}
					}
					System.out.println(flag? "Prime" : "Not prime");
					break;
			case 3: System.out.println("Enter the number to check factorial");
					inputNumber = sc.nextInt();
					factor = 1;
					if(inputNumber<0) {
						System.out.println("Invalid entry");
					}
					else {
						for(int i=1;i<=inputNumber;i++) {
							factor*=i;
						}
						System.out.println("Factorial is: " +factor);
					}
					break;
			case 4: System.out.println("Bye bye");
					break;
			default:System.out.println("Invalid entry");
					break;
			}
		}while(choice!=4);
		
		//Grade calculator
		System.out.println("Enter the marks: ");
		int marks = sc.nextInt();
		if(marks <0 || marks > 100) {
			System.out.println("Invalid entry");
		}
		else if(marks >= 90) {
			System.out.println("Grade A");
		}
		else if(marks >= 75) {
			System.out.println("Grade B");
		}
		else if(marks >= 50) {
			System.out.println("Grade C");
		}
		else {
			System.out.println("Failed");
		}
		

		sc.close();

	}

}
