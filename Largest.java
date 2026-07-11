package com.pooja;
import java.util.Scanner;
public class Largest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter three number:");

        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        // find the largest no of three no\\
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }

            System.out.println("Maximum no is: " + max);

    }
}



