import java.util.Scanner;
public class rectangle {
    public static void main(String[] args) {
    //     int rows = 4; // Number of rows
    //     int columns = 6; // Number of columns

    //     for (int i = 1; i <= rows; i++) {
    //         for (int j = 1; j <= columns; j++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }

//through user input
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        int columns = scanner.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= columns; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        scanner.close();
     }
}
