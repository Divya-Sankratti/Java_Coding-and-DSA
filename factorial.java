//write a factorial code useing fuction
import java.util.Scanner;

public class factorial {
	public static void factFunction(int n) {
		if (n < 0) {
			System.out.println("Factorial is not defined for negative numbers.");
			return;
		}

		long factorial = 1;
		for (int i = 2; i <= n; i++) {
			factorial *= i;
		}
		System.out.println(factorial);
	}

	public static void main(String[] args) {
		if (args.length > 0) {
			factFunction(Integer.parseInt(args[0]));
			return;
		}

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		factFunction(n);
		sc.close();
	}
}