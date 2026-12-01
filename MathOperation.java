import java.util.Scanner;
public class MathOperation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number: ");
        int a=sc.nextInt();
        System.out.print("Enter Second Number: ");
        int b=sc.nextInt();
        int result;
          result = a+b;
        // result =a-b;
        // result = a*b;
        // result = a/b;
        // result = a%b;

        System.out.print("After using Mathemetical Operation: "+ result);

        sc.close();
        
    }
    
}
