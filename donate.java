import java.util.Scanner;
import java.util.Arrays;

public class donate_update {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the number of donors: ");
        int numberOfDonors = scanner.nextInt();
        scanner.nextLine(); 
        System.out.println(" ");
        
        String[] donorNames = new String[numberOfDonors];
        for (int i = 0; i < numberOfDonors; i++) {
            System.out.print("Enter name for donor " + (i + 1) + ": ");
            donorNames[i] = scanner.nextLine(); 
            System.out.println(" ");
        }
        
        System.out.println("Enter the ages of the donors:");
        int[] ages = new int[numberOfDonors];
        System.out.println(" ");
        for (int i = 0; i < numberOfDonors; i++) {
            System.out.print("Enter the age of " + donorNames[i] + ": ");
            ages[i] = scanner.nextInt();
            System.out.println(" ");
        }
        
        System.out.print("Available blood types: ");
        String[] bloodTypes = { "A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-" };
        System.out.println(Arrays.toString(bloodTypes));
        System.out.println(" ");
        
        System.out.println("Enter their blood types:");
        String bloodInput;
        System.out.println(" ");
        
        for (int i = 0; i < numberOfDonors; i++) {
            if (ages[i] < 18) {
                System.out.println("Notice: " + donorNames[i] + " is ineligible to donate (Must be 18 or older).");
                System.out.println("----------------------------------------");
                continue;             }

            while (true) {
                System.out.print("Enter blood type for " + donorNames[i] + ": ");
                bloodInput = scanner.next();
                bloodInput = bloodInput.toUpperCase(); 
                System.out.println(" ");
                
                if (getDonationCompatibility(bloodInput).equals("Invalid Blood Type")) {
                    System.out.println("Invalid blood type! Please enter a valid type from the list.");
                    System.out.println(" "); 
                } else {
                    System.out.println(donorNames[i] + " can donate to blood types: " + getDonationCompatibility(bloodInput));
                    System.out.println(donorNames[i] + " can receive from blood types: " + getReceptionCompatibility(bloodInput));
                    System.out.println("----------------------------------------");
                    break; 
                }
            }
        }
        scanner.close(); 
    }

    public static String getDonationCompatibility(String blood) {
        if (blood.equals("A+")) return "A+, AB+";
        else if (blood.equals("A-")) return "A+, A-, AB+, AB-";
        else if (blood.equals("B+")) return "B+, AB+";
        else if (blood.equals("B-")) return "B+, B-, AB+, AB-";
        else if (blood.equals("O+")) return "A+, B+, O+, AB+";
        else if (blood.equals("O-")) return "All blood types";
        else if (blood.equals("AB+")) return "AB+";
        else if (blood.equals("AB-")) return "AB+, AB-";
        else return "Invalid Blood Type";
    }

    public static String getReceptionCompatibility(String blood) {  
        if (blood.equals("A+")) return "A+, A-, O+, O-";
        else if (blood.equals("A-")) return "A-, O-";
        else if (blood.equals("B+")) return "B+, B-, O+, O-";
        else if (blood.equals("B-")) return "B-, O-";
        else if (blood.equals("O+")) return "O+, O-";
        else if (blood.equals("O-")) return "O-";
        else if (blood.equals("AB+")) return "All blood types";
        else if (blood.equals("AB-")) return "A-, B-, AB-, O-";
        else return "Invalid Blood Type";
    }
}
