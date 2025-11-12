		//5.16

import java.util.Scanner;

public class BarChart {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 numbers between 1 and 30:");
        for (int count = 0; count < numbers.length; count++) {
            numbers[count] = input.nextInt();
        }

        System.out.println("\nBar Chart:");
        for (int num : numbers) {
            for (int counter = 0; counter < num; counter++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}