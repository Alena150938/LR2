package project1;

import java.util.Scanner;

public class lesson2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);  
        
        System.out.print("Введите целое число: ");  
          
        int number = in.nextInt();
        
        if (number % 5 == 2 && number % 7 == 1) {  
            System.out.println("Число удовлетворяет обоим условиям!");  
        } else {
          
        System.out.println("Число не удовлетворяет условиям.");  
		  
		if (number % 5 != 2) {  
		    System.out.println("При делении на 5 остаток не равен 2");  
		}  
		if (number % 7 != 1) {  
		    System.out.println("При делении на 7 остаток не равен 1");  
		}  
          
        in.close(); 
        }  
          
	}
}

