import java.util.Scanner;

/**
 * Voting Eligibility Checker (Micro Project)
 * Course   : OOP with Java (1BCS302)
 * Level    : Basic
 * Concepts : Arrays, logical operators, loops, counters
 *
 * A citizen can vote only if: age >= 18 AND is a citizen.
 */
public class VotingEligibilityChecker {

    static final int VOTING_AGE = 18;

    // Logical operator (&&) decides eligibility
    static boolean isEligible(int age, boolean isCitizen) {
        return age >= VOTING_AGE && isCitizen;
    }

    // Gives the reason for the result
    static String getReason(int age, boolean isCitizen) {
        if (age < VOTING_AGE && !isCitizen) {
            return "Under 18 and not a citizen";
        } else if (age < VOTING_AGE) {
            return "Under 18";
        } else if (!isCitizen) {
            return "Not a citizen";
        }
        return "Age and citizenship criteria met";
    }

    // Reads a valid age (0 - 120), keeps asking until correct
    static int readAge(Scanner sc) {
        while (true) {
            System.out.print("  Age: ");
            try {
                int age = Integer.parseInt(sc.nextLine().trim());
                if (age >= 0 && age <= 120) {
                    return age;
                }
            } catch (NumberFormatException e) {
                // fall through to error message
            }
            System.out.println("  Invalid age! Enter a number between 0 and 120.");
        }
    }

    // Reads citizenship flag as y/n
    static boolean readCitizen(Scanner sc) {
        while (true) {
            System.out.print("  Citizen? (y/n): ");
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("y")) {
                return true;
            } else if (input.equals("n")) {
                return false;
            }
            System.out.println("  Invalid input! Enter y or n.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== VOTING ELIGIBILITY CHECKER =====");

        // Read number of citizens
        int n = 0;
        while (n <= 0) {
            System.out.print("Enter number of citizens: ");
            try {
                n = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                n = 0;
            }
            if (n <= 0) {
                System.out.println("Please enter a positive number.");
            }
        }

        // Arrays to store citizen data
        String[] names = new String[n];
        int[] ages = new int[n];
        boolean[] citizens = new boolean[n];

        // Input loop
        for (int i = 0; i < n; i++) {
            System.out.println("\nCitizen " + (i + 1) + ":");
            System.out.print("  Name: ");
            names[i] = sc.nextLine().trim();
            ages[i] = readAge(sc);
            citizens[i] = readCitizen(sc);
        }

        // Counters
        int eligibleCount = 0;
        int ineligibleCount = 0;
        int underAgeCount = 0;
        int notCitizenCount = 0;

        // Result table
        System.out.println("\n======================= RESULT TABLE =======================");
        System.out.printf("%-4s %-15s %-5s %-8s %-12s %s%n",
                "No.", "Name", "Age", "Citizen", "Status", "Reason");
        System.out.println("------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            boolean eligible = isEligible(ages[i], citizens[i]);

            if (eligible) {
                eligibleCount++;
            } else {
                ineligibleCount++;
                if (ages[i] < VOTING_AGE) {
                    underAgeCount++;
                }
                if (!citizens[i]) {
                    notCitizenCount++;
                }
            }

            System.out.printf("%-4d %-15s %-5d %-8s %-12s %s%n",
                    (i + 1),
                    names[i],
                    ages[i],
                    citizens[i] ? "Yes" : "No",
                    eligible ? "ELIGIBLE" : "INELIGIBLE",
                    getReason(ages[i], citizens[i]));
        }

        // Summary
        System.out.println("\n========================= SUMMARY ==========================");
        System.out.println("Total citizens checked : " + n);
        System.out.println("Eligible to vote       : " + eligibleCount);
        System.out.println("Ineligible             : " + ineligibleCount);
        System.out.println("  - Under 18           : " + underAgeCount);
        System.out.println("  - Not a citizen      : " + notCitizenCount);
        System.out.println("============================================================");

        sc.close();
    }
}
