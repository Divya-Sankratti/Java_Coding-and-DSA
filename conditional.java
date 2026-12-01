import java.util.Scanner;
public class conditional {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Age=");
        int age=sc.nextInt();
        
        if(age>=18&&age<=26){
            System.out.println("You are eligible to vote");
        }
        else if(age<18){
            System.out.println("You are not eligible to vote");
        }
        else if(age>=21 && age<=60){
            System.out.println("You are eligible for senior citizen benefits");
        }
        else{
            System.out.println("Invalid age");
        
        }
        sc.close();
        
        
    }
}