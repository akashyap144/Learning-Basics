import java.util.Scanner;
public class Code8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Marks: ");
        int n = sc.nextInt();
        if (n<=70) {
            System.out.println("fail");

        } else if (n <= 80) {
            System.out.println("c");

        } else if (n <= 90) {
            System.out.println("B");

        } else if (n <= 100) {
            System.out.println("A");

        }

       sc.close();
    }

}
