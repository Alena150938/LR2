package project1;

import java.util.Scanner;

public class lesson4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Scanner in = new Scanner(System.in);  
        
        System.out.print("Введите число: ");  
           
        int number = in.nextInt();  
           
        if (5 <= number && number <= 10) {  
            System.out.println("Число удовлетворяет условиям" );  
        } else {  
            System.out.println("Число не удовлетворяет условиям ");
    		if (number < 5) {  
    		    System.out.println("Число < 5");  
    		}  
    		if (number > 10) {  
    		    System.out.println("Число > 10");  
    		}  
              
        }  
           
        in.close();	
	}

}
