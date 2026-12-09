package DSA;

import java.util.Scanner;

public class pattern8and9 {

	public static void Pattern(int n) {  
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<i; j++) {
				System.out.print(" ");
			}
			
			for(int j=0; j<2*n-(2*i+1); j++) {
				System.out.print("*");
			}
			for(int j=0; j<i; j++) {
				System.out.print(" ");
			}
			System.out.println();
		}
	}
		public static void pattern8(int n) {
			//main loop to print 
			for(int i=0; i<n; i++) {
				//J loop for space
				for(int j=0; j<n-i-1; j++) {
					System.out.print(" ");
				}
				//For Star
				for(int j=0; j<2*i+1; j++) {
					System.out.print("*");
				}
				//for space
				for(int j=1; j<n-i-1; j++) {
					System.out.print(" ");
				}
				System.out.println();
				
			}
		}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		pattern8(n);
		Pattern(n);
		sc.close();
		

	}

}
