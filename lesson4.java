 package Laba1;
 import java.util.Scanner;

public class lesson4 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Введите число: ");
		int number = scanner.nextInt();
			
		if (number >= 5 && number <= 10) {
			System.out.println("Число подходит");
		} else {
			System.out.println("число НЕ подходит");
		}	
	}
}