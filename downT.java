package DSA;

import java.util.Scanner;

public class downT {
	public static void pattern6(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<n-i+1;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		// Creating Scanner object for user input
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		pattern6(n);
		sc.close();
		

	}

}
