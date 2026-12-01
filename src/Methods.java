import java.util.Scanner;

public class Methods {

	 public static void main(String[] args) {
		 
		 Scanner sc = new Scanner(System.in);
		 int choice,a, originalNumber, num, quantity;
		 double price;
		 greet("Radhika");
		 greet("Kunji");   
		 System.out.println(add(3,2));
		 System.out.println(add(2.5,7.5));
		 System.out.println(add(1,2,3));
		 isEven(11);
		 max(1,2,3);
		 do {
				System.out.println("\n1. Check prime, \n2. Factorial, \n3. Exit.");
				System.out.println("Enter the choice: ");
				choice = sc.nextInt();
				switch(choice) {
				case 1: System.out.println("Enter the number: ");
						a = sc.nextInt();
						isPrime(a);
						break;
				case 2: System.out.println("Enter the number: ");
						a = sc.nextInt();
						factorial(a);
						break;
				case 3: System.out.println("Bye");
						break;
				default:System.out.println("Invalid entry");
						break;
				}
		 	}while(choice!=3);
		 System.out.println("Enter the number to reverse: ");
		 originalNumber = sc.nextInt();
		 num = originalNumber;
		 System.out.println(reverse(num));
		 palindrome(originalNumber);
		 System.out.println("Enter the quantity: ");
		 quantity = sc.nextInt();
		 System.out.println("Enter the price: ");
		 price = sc.nextDouble();
		 System.out.println("The final price is: " +(calculateFinalPrice(price, quantity)));
	 }
	 
	//Write greet(String name) that prints a greeting.Call it with two different names.
	 static void greet(String name) {
		 System.out.println("Hey whats up " +name);
	 }
	 
	 //Write add three ways: add(int, int), add(double, double), add(int, int, int). 
	 //Call all three and confirm each one runs.
	 static int add(int a, int b) {
		 return a+b;
	 }
	 
	 static double add(double a, double b) {
		 return a+b;
	 }
	 
	 static int add(int a, int b, int c) {
		 return a+b+c;
	 }
	 
	 //Write isEven(int) and max(int, int, int). Use them from main.
	 
	 static void isEven(int num) {
		 if(num%2 == 0) {
			 System.out.println("Even");
		 }
		 else {
			 System.out.println("Odd");
		 }
	 }
	 
	 static void max(int a, int b, int c) {
		 if(a>b && a>c) {
			 System.out.println(a + " is largest");
		 }
		 else if(b>a && b>c) {
			 System.out.println(b +" is largest");
		 }
		 else {
			 System.out.println(c +" is largest");
		 }
	 }
	 
	 //Refactor your menu program: write isPrime(int) and factorial(int) as methods, 
	 //and make each switch case a short call. Re-run your 9-step test table.
	 
	 static void isPrime(int a) {
		 boolean flag = true;
		 if(a<=1) {
			 flag = false;
		 }
		 else {
			 for(int i=2;i<=Math.sqrt(a);i++) {
				 if(a%i==0) {
					 flag=false;
					 break;
				 }
			 }
		 }
		 System.out.println(flag? "Prime" : "Not Prime");
	 }
	 
	 static void factorial(int a) {
		 long factorial = 1;
		 if(a<=0) {
			 System.out.println("Invalid entry");
		 }
		 else {
			 for(int i=1;i<=a;i++) {
				 factorial*=i;
			 }
			 System.out.println("Factorial is: " +factorial);
		 }
		 
	 }
	 
	 //Write reverse(int) that returns the reversed number, 
	 //then isPalindrome(int) that calls reverse.
	 
	 static int reverse(int num) {
		 int reverseNumber=0;
		 while(num>0) {
			 int newNum = num/10;
			 int lastDigit = num%10;
			 reverseNumber = reverseNumber*10+lastDigit;
			 num = newNum; 
		 }
		 return reverseNumber;
	 }
	 
	 static void palindrome(int originalNumber) {
		 if(reverse(originalNumber)==originalNumber) {
			 System.out.println("Palindrome");
		 }
		 else {
			 System.out.println("Not palindrome");
		 }
	 }
	 
	 static double calculateFinalPrice(double price, int quantity) {
		 double total = price * quantity;
		 if(total>1000) {
			 double finalAmount = total - (total*.1);
			 return finalAmount;
		 }
		 else {
			 return total;
		 }
		 
	 }
}
