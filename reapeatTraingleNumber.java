package DSA;

import java.util.Scanner;

public class reapeatTraingleNumber {
	public static void repeatNum(int n) {
		for(int i=1;i<n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(i);
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		repeatNum(n);
		sc.close();

	}

}
