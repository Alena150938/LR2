package project1;

import java.util.Scanner;

public class lesson1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner in = new Scanner(System.in);  
         
        System.out.print("Введите целое число: ");  
           
        int number = in.nextInt();  
           
        if (number % 3 == 0) {  
            System.out.println("Число " + number + " делится на 3 без остатка");  
        } else {  
            System.out.println("Число " + number + " не делится на 3 без остатка");  
        }  
           
        in.close();   
	}

}
