			//5.15

public class TrianglePrinting {
    public static void main(String[] args) {
        int rows = 10;




//Pattern (a)
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++)
                System.out.print('*');
            System.out.println();
        }

        System.out.println();

        // Pattern (b)
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= i; j++)
                System.out.print('*');
            System.out.println();
        }

        System.out.println();









//Pattern (c)
        for (int i = rows; i >= 1; i--) {
            for (int j = 1; j <= rows - i; j++)
                System.out.print(' ');
            for (int j = 1; j <= i; j++)
                System.out.print('*');
            System.out.println();
        }

        System.out.println();











// Pattern (d)
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows - i; j++)
                System.out.print(' ');
            for (int j = 1; j <= i; j++)
                System.out.print('*');
            System.out.println();
        }
    }
}