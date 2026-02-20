import java.util.Scanner;

public class SquareRootExample { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
        
        System.out.print("Enter a number: ");
        double num = sc.nextDouble();
        
        double result = Math.sqrt(num);
        
        System.out.println("Square Root: " + result);
        
        sc.close();
    }
}
