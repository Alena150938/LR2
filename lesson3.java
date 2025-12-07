package project1;

import java.util.Scanner;

public class lesson3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);  
        
        System.out.print("Введите число: ");  
           
        int number = in.nextInt();  
           
        if (number % 4 == 0 && number > 10) {  
            System.out.println("Число удовлетворяет условиям" );  
        } else {  
            System.out.println("Число не удовлетворяет условиям ");
    		if (number % 4 != 0) {  
    		    System.out.println("При делении на 4 остаток не равен 0");  
    		}  
    		if (number < 10) {  
    		    System.out.println("Число меньше 10");  
    		}  
              
        }  
           
        in.close();	
	}

}
