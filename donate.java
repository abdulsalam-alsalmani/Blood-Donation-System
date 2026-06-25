import java.util.Scanner;
import java.util.Arrays;
public class donate {
  public static void main(String[] args) {
    Scanner most5dm = new Scanner(System.in);
    System.out.print("Enter the number of donors: ");
    int donors = most5dm.nextInt();
    System.out.println(" ");
    String[] donor = new String[donors];
    for (int i = 0; i < donors; i++) {
      System.out.print("Enter the name " + (i + 1) + ": ");
      donor[i] = most5dm.next();
      System.out.println(" ");
    }
    System.out.println("Enter the ages of the donors");
    int[] age = new int[donors];
    System.out.println(" ");
    for (int i = 0; i < donors; i++) {
      System.out.print("Enter age your " + donor[i] + ": ");
      age[i] = most5dm.nextInt();
      System.out.println(" ");
    }
    System.out.print("What are their blood types? ");
    String[] BloodTypes = { "A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-" };
    System.out.println(Arrays.toString(BloodTypes));
    System.out.println(" ");
    System.out.println("Enter their blood types");
    String blood;
    String blood2;
    System.out.println(" ");
    for (int i = 0; i < donors; i++) {
      System.out.print("Enter blood type your " + donor[i] + ": ");
      blood = most5dm.next();
      System.out.println(" ");
      System.out.println(donor[i] + " can donate to blood types " + ": " + donate(BloodTypes, blood));
      System.out.println("");
      System.out.println(donor[i] + " can receive to blood types " + ": " + receive(BloodTypes, blood));
      System.out.println("");
    }
  }

  public static String donate(String[] BloodTypes, String blood) {
      if (blood.equals("A+"))
        return "A+, AB+";
      else if (blood.equals("A-"))
        return "A+, A-, AB+, AB-";
      else if (blood.equals("B+"))
        return "B+, AB+";
      else if (blood.equals("B-"))
        return "B+, B-, AB+, AB-";
      else if (blood.equals("O+"))
        return "A+, B+, O+, AB+";
      else if (blood.equals("O-"))
        return "All blood types";
      else if (blood.equals("AB+"))
        return "AB+";
      else if (blood.equals("AB-"))
        return "AB+, AB-";
      else
        return "Invalid Blood Type";
    }

  public static String receive(String[] BloodTypes2, String blood2) {  
      if (blood2.equals("A+"))
        return "A+, A-, O+, O- ";
      else if (blood2.equals("A-"))
        return "A-, O- ";
      else if (blood2.equals("B+"))
        return "B+, B-, O+, O- ";
      else if (blood2.equals("B-"))
        return "B-, O- ";
      else if (blood2.equals("O+"))
        return "O+, O- ";
      else if (blood2.equals("O-"))
        return "O- ";
      else if (blood2.equals("AB+"))
        return "All blood types ";
      else if (blood2.equals("AB-"))
        return "A-, B-, AB-, O- ";
      else
        return "Invalid Blood Type";
    }
    
}
