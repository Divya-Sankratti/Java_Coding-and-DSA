package DSA;

import java.util.Scanner;

public class traingle1 {
	//Fuction
	public static void pattern8(int n) {
		//main loop to print 
		for(int i=0; i<n; i++) {
			//J loop for space
			for(int j=0; j<n-i-1; j++) {
				System.out.print(" ");
			}
			//For Star
			for(int j=0; j<2*i+1; j++) {
				System.out.print(" *");
			}
			//for space
			for(int j=0; j<n-i-1; j++) {
				System.out.print(" ");
			}
			System.out.println();
			
		}
	}

	public static void main(String[] args) {
		// Scanner for user input
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		pattern8(n);
		sc.close();

	}

}
