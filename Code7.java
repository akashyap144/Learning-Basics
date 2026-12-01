package Practice_Day03;

import java.util.Scanner;

public class Code7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Age: ");
        int n = sc.nextInt();
        System.out.print("your Nationality: ");
        String b = sc.next();
        if (n >= 18 && b.equals("Indian")) {
            System.out.println("you are Eligible");
        } else {
            System.out.println("not eligible");
        }
            sc.close();

        }
    }

