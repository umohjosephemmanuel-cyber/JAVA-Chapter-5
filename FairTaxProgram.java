			//5.31



public class FairTaxProgram {
public static void main(String[]args) {

Scanner input = new Scanner(System.in);


double housing, food, clothing, transport, education, healthcare, vacation;
System.out.print("Enter housing expenses: ");
housing = input.nextDouble();
System.out.print("Enter food expenses: ");
food = input.nextDouble();


double totalExpenses = housing + food + clothing + transport + education + healthcare + vacation;
double fairTax = totalExpenses * 0.23; 

System.out.printf("Estimated FairTax: $%.2f%n", fairTax);