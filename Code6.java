package Practice_Day03;

import java.util.Scanner;

public class Code6 {

    public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
        System.out.print("Enter Your Age: ");
        int n = sc.nextInt();
        if (n >= 18) {
            System.out.println("You are Eligible for Vote");

        } else {
            System.out.println("You are not Eligible ");

        }
            sc.close();
        }
        }




