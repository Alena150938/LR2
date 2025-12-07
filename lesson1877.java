package Timus;

import java.util.Scanner;

public class lesson1877 {

	public static void main(String[] args) {

		try (Scanner in = new Scanner(System.in)) {
			String firstLock = in.nextLine().trim();
			String secondLock = in.nextLine().trim();
			
			for (int n = 0; n <= 9999; n++) {
				
			    String attemptedCode = String.format("%04d", n);
			    
			    if (n % 2 == 0) {
			    	
			        if (attemptedCode.equals(firstLock)) {
			            System.out.println("yes");
			            return;
			        }
			    } else {

			        if (attemptedCode.equals(secondLock)) {
			            System.out.println("yes");
			            return;
			        }
			    }
			}
			
			System.out.println("no");
			in.close();
		}
    }  
	}