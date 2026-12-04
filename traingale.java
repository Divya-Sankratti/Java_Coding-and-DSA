//user input asked pattern with fuction using pattern 
import java.util.Scanner;
public class traingale {
    

    public static void printTriangle(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*");

            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //System.out.print("Enter the number of rows for the triangle: ");
        int n = scanner.nextInt();
        printTriangle(n);
        scanner.close();
    }
    
    
}