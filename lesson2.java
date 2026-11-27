 package Laba1;
 import java.util.Scanner;

public class lesson2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Введите число: ");
		int number = scanner.nextInt();
			
		if (number % 5 == 2 && number % 7 == 1) {
			System.out.println("Число подходит");
		} else {
			System.out.println("число НЕ подходит");
		}	
	}
}