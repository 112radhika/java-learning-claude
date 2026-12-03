import java.util.Scanner;

public class Methods {

	 public static void main(String[] args) {
		 
		 Scanner sc = new Scanner(System.in);
		 int choice,a, originalNumber, num, quantity;
		 double price;
		 greet("Radhika");
		 greet("Kunji");   
		 System.out.println(add(3,4));
		 System.out.println(add(2.5,7.5));
		 System.out.println(add(1,2,3));
		 System.out.println(isEven(11)? "Even" : "Odd");	 
		 System.out.println(max(1,2,3));
		 do {
				System.out.println("\n1. Check prime, \n2. Factorial, \n3. Exit.");
				System.out.println("Enter the choice: ");
				choice = sc.nextInt();
				switch(choice) {
				case 1: System.out.println("Enter the number: ");
						a = sc.nextInt();
						System.out.println(isPrime(a)? "Prime" : "Not Prime");
						break;
				case 2: System.out.println("Enter the number: ");
						a = sc.nextInt();
						if(a<0) {
							System.out.println("Invalid entry");
						}
						else {
							System.out.println("Factorial is: " +factorialProgram(a));
						}
						break;
				case 3: System.out.println("Bye");
						break;
				default:System.out.println("Invalid entry");
						break;
				}
		 	}while(choice!=3);
		 System.out.println("Enter the number to reverse: ");
		 originalNumber = sc.nextInt();
		 System.out.println(reverse(originalNumber));
		 System.out.println(isPalindrome(originalNumber) ? "Palindrome" :"Not Palindrome");
		 System.out.println("Enter the quantity: ");
		 quantity = sc.nextInt();
		 System.out.println("Enter the price: ");
		 price = sc.nextDouble();
		 System.out.println("The final price is: " +(calculateFinalPrice(price, quantity)));
		 int x = 6, y=7;
		 swap(x,y);
		 System.out.println("In main: " + x + " " + y);
		 launchBrowser("Chrome");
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
	 
	 static boolean isEven(int num) {
		 return num%2 == 0;
	 }
	 
	 static int max(int a, int b, int c) {
		 if(a>=b && a>=c) {
			 return a;
		 }
		 else if(b>=a && b>=c) {
			 return b;
		 }
		 else {
			 return c;
		 }
	 }
	 
	 //Refactor your menu program: write isPrime(int) and factorial(int) as methods, 
	 //and make each switch case a short call. Re-run your 9-step test table.
	 
	 static boolean isPrime(int a) {
		 
		 if(a<=1) {
			 return false;
		 }
		 for(int i=2;i<=Math.sqrt(a);i++) {
			if(a%i==0) {
					return false;
			}
		 }
		 return true;
	 }
	 
	 static long factorialProgram(int a) {
		 long factorial = 1;
		 for(int i=1;i<=a;i++) {
			factorial*=i;
		 }
		 return factorial;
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
	 
	static boolean isPalindrome(int originalNumber) {
		 return reverse(originalNumber)==originalNumber;
	 }
	 
	 //Write calculateFinalPrice(double price, int quantity) 
	 //that returns the total after a 10% discount when the total is above 1000.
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
	 
	 //Write a swap(int a, int b) method that swaps the values inside, 
	 //print them inside and after the call in main
	 static void swap(int a, int b) {
		 System.out.println("Before swapping: "+a+" "+b);
		 a = a+b;
		 b = a-b;
		 a = a-b;
		 System.out.println("After swapping: "+a+" "+b); 
	 }
	 
	 static void launchBrowser(String browser) {
		    switch (browser.toLowerCase()) {
		        case "chrome" -> System.out.println("Launching Chrome");
		        case "firefox" -> System.out.println("Launching Firefox");
		        default -> System.out.println("Unsupported browser");
		    }
		}
	 
	 
}
