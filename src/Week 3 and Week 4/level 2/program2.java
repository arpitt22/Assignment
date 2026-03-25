import java.util.Scanner;

public class program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get inputs
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter years of service: ");
        int years = sc.nextInt();

        double bonus = 0;

        // Check eligibility
        if (years > 5) {
            bonus = salary * 0.05;
        }

        // Output result
        System.out.println("Bonus amount: " + bonus);

        sc.close();
    }
}
