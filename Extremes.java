import java.util.Scanner;

	public class Extremes {
	public static void main(String[]args) {

		Scanner input = new Scanner(System.in);

		System.out.print("Enter the numbers of values you want to input: ");
		int count = input.nextInt();

		if(count <=0){
		System.out.println("Please enter a positive number of values");
		return; 
		}
	int minimum = 0;
	int maximum = 0;
	int sumOfExtremes;


	System.out.print("Enter integer 1: ");
	int currentvalue = input.nextInt();
	minimum = currentvalue;
	maximum = currentvalue;

	for(int counter=2; counter<=count; counter++) {
		System.out.print("Enter integer" + counter + ": ");
		currentvalue = input.nextInt();

		if(currentvalue < minimum) {
		   minimum = currentvalue;
		}
		if(currentvalue > maximum) {
		   maximum = currentvalue;
		}
	}

	sumOfExtremes = minimum = maximum;

	System.out.println("Minimum value: " + minimum);
	System.out.println("Maximum value: " + maximum);
	System.out.println("Sum of the two extremes: " + sumOfExtremes);
}
}