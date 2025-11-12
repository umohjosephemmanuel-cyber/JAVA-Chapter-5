		//5.17


import java.util.Scanner;

public class StudentGrades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int countA=0, countB = 0, countC = 0, countD = 0;

        for (int count = 1; count <= 5; count++) {
            System.out.print("Enter student " + count + " name: ");
            String name = input.next(); 

            System.out.print("Enter grade (A-D): ");
            char grade = input.next().toUpperCase().charAt(0);

            switch (grade) {
                case 'A': countA++; break;
                case 'B': countB++; break;
                case 'C': countC++; break;
                case 'D': countD++; break;
                default: System.out.println("Invalid grade entered.");
            }
        }

        System.out.println("\nGrade Summary:");
        System.out.println("A: " + countA);
        System.out.println("B: " + countB);
        System.out.println("C: " + countC);
        System.out.println("D: " + countD);
    }
}