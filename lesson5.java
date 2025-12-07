package project1;

import java.util.Scanner;

public class lesson5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in); 
  
			
			System.out.print("Введите целое число: ");  
			long number = in.nextLong();  
			  
			number = Math.abs(number);  
			  
			int thousands = (int) (number / 1000) % 10;  
			  
			System.out.println("Количество тысяч в числе: " + thousands);
			
			in.close();
   }
		}  


