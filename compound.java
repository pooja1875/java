import java.util.Scanner;

public class compound {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Principal Amount: ");
        double principal = scanner.nextDouble();
        System.out.print("Enter Annual Interest Rate (in %): ");
        double rate = scanner.nextDouble();
        System.out.print("Enter Time Period (in years): ");
        double time = scanner.nextDouble();
        System.out.print("Enter Compounding Frequency per year (e.g., 1 for yearly, 4 for quarterly, 12 for monthly): ");
        int n = scanner.nextInt();
        double rateDecimal = rate / 100.0;
        double amount = principal * Math.pow((1 + (rateDecimal / n)), (n * time));
        double compoundInterest = amount - principal;
        System.out.println("Compound interset is "+ compoundInterest);
        System.out.println("Total Final Amount:"+ amount);
        scanner.close();
    }
}
