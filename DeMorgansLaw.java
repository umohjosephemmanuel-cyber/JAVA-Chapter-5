			//5.23


public class DeMorgansLaw {
    public static void main(String[] args) {
        int x = 4, y = 8, a = 3, b = 5, g = 5, i = 2, j = 10;

        System.out.println((x < 5) && (y >= 7) == (x >= 5 && y < 7));
        System.out.println((a == b) || (g = 5) == (a = b || g == 5));
        System.out.println(((x <= 8) && (y > 4)) == (x > 8 || y <= 4));
        System.out.println(((i > 4) || (j <= 6)) == (i <= 4 && j > 6));
    }
}