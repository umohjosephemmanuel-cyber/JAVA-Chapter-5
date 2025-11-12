			//5.22



public class TrianglePatterns {
    public static void main(String[] args) {
        int size = 10;

        for (int row = 1; row <= size; row++) {
        for (int col = 1; col <= row; col++) System.out.print("*");
        for (int col = row + 1; col <= size; col++) System.out.print(" ");

        System.out.print("   ");

            
            for (int col = row; col <= size; col++) System.out.print("*");
            for (int col = 1; col < row; col++) System.out.print(" ");

            System.out.print("   ");

           
            for (int col = 1; col < row; col++) System.out.print(" ");
            for (int col = row; col <= size; col++) System.out.print("*");

            System.out.print("   ");

      
            for (int col = 1; col <= size - row; col++) System.out.print(" ");
            for (int col = size - row + 1; col <= size; col++) System.out.print("*");

            System.out.println();
        }
    }
}