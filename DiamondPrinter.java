		//5.25


import java.util.Scanner;

public class DiamondPrinter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int rows;
        do {
            System.out.print("Enter an odd number between 1 and 19: ");
            rows = input.nextInt();
        } while (rows < 1 || rows > 19 || rows % 2 == 0);

        int mid = rows / 2;

      
        for (int count = 0; count <= mid; count++) {
            for (int counter = 0; counter < mid - i; counter++) {
                System.out.print(" ");
            }
            for (int jet = 0; jet < 2 * count + 1; jet++) {
                System.out.print("*");
            }
            System.out.println();
        }

    
        for (int lit = mid - 1; lit >= 0; lit--) {
            for (int jot = 0; jot < mid - lit; jot++) {
                System.out.print(" ");
            }
            for (int lit = 0; lit < 2 * jot + 1; lit++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}