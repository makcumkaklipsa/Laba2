 package Laba1;
 import java.util.Scanner;

public class lesson5 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Введите число: ");
		int number = scanner.nextInt();
			
		int thousands = (number / 1000) % 10;
			System.out.println("Количество тысяч (четвёретая цифра справа): " + thousands);
		}	
	}