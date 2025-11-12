			//5.14

public class CompoundInterest {
    public static void main(String[] args) {
        double principal = 1000.0; 
        int years = 10;           

        
        for (int rate = 5; rate <= 10; rate++) {
            double interestRate = rate / 100.0; 

            System.out.printf("%nCompound interest for rate %d%%%n", rate);
            System.out.printf("%s%20s%n", "Year", "Amount on deposit");

            
        for (int year = 1; year <= years; year++) {
            double amount = principal * Math.pow(1.0 + interestRate, year);
            System.out.printf("%4d%,20.2f%n", year, amount);
}
}
}
}





