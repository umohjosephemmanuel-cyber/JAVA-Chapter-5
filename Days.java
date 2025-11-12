		//5.29


public class Days {
public static void main(String[]args) {


for (int day = 1; day <= 12; day++) {
    System.out.print("On the ");



    switch (day) {
        case 1: System.out.print("first"); break;
        case 2: System.out.print("second"); break;
        case 3: System.out.print("third"); break;
       
    }
    System.out.println(" day of Christmas my true love gave to me:");



    switch (day) {
        case 12: System.out.println("Twelve drummers drumming");
        case 11: System.out.println("Eleven pipers piping");
        case 10: System.out.println("Ten lords a-leaping");
     
        case 1: System.out.println("A partridge in a pear tree");
    }
    System.out.println();
}