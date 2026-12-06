package DSA;

import java.util.Scanner;

public class downT2 {
	//create a function
	public static void pattern7(int n) {
		//Outer loop for rows
		for(int i=1;i<=n;i++) {
			//Inner loop for columns
			for(int j=1;j<n-i+1;j++) {
				//print outer loop for same number using down traingle
				System.out.print(i);
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		// Create Scanner object for user input
		Scanner sc=new Scanner(System.in);
		//call the object
		int n=sc.nextInt();
		//Call the fuction
		pattern7(n);
		//close the scanner for avoid leakage of data
		sc.close();

	}

}
