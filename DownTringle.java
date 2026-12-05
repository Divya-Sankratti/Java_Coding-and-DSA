package DSA;

import java.util.Scanner;

public class DownTringle {
	public static void ultaTrai(int n) {
		for(int i=1; i<=n; i++) {
			for(int j=0; j<n-i+1; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		ultaTrai(n);
		sc.close();
	}

}
