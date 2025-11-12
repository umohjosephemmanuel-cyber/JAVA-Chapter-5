			//5.20

public class PiApproximation {
    public static void main(String[] args) {
        double pi = 0.0;
        int terms = 200000;
        int firstMatch = -1;

        for (int count = 0; count < terms; count++) {
            double term = ((count % 2 == 0) ? 1.0 : -1.0) / (2 * count + 1);
            pi += term;

            double approx = 4 * pi;

            if (firstMatch == -1 && String.format("%.5f", approx).equals("3.14159")) {
                firstMatch = count + 1;
            }

            if (count % 20000 == 0) { 
                System.out.printf("After %d terms: %.6f%n", count + 1, approx);
            }
        }

        System.out.println("\nFirst match with 3.14159 at term: " + firstMatch);
    }
}
