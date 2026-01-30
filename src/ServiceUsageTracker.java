import java.util.Scanner;
public class ServiceUsageTracker {

    static double totalUnits = 10;
    static double usedUnits = 0;

    public static void consumeUnits(double units){
        double remainingUnits = totalUnits - usedUnits;

        if(units <=0 ){
            System.out.println("The units must not be zero or less");
                return;
        }
        else if (units > remainingUnits) {
            System.out.println("Not enough units remaining, remaining units are : "+remainingUnits);
            return;

        }
        else {
            usedUnits +=units;
            System.out.println("Units consumed successfully");
        }
    }

    public static void checkRemainingUnits(){
        double remainingUnits = totalUnits - usedUnits;
        System.out.println("The remaining units are: " + remainingUnits);

    }

    public static void checkUsagePercentage(){
        if (totalUnits == 0){
            System.out.println("Invalid division");
        }
        else {
            double percentage = (usedUnits / totalUnits) * 100;
            System.out.println("usage percentage equals to : " + percentage);
        }
    }
    public static void resetUsage(){
        usedUnits = 0;
        System.out.println("Usage has been reset successfully");
    }

    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         int choice;

        do {
            System.out.println("\n--- Service Usage Tracker Menu ---");
            System.out.println("1. Consume Service Units");
            System.out.println("2. Check Remaining Units");
            System.out.println("3. View Usage Percentage");
            System.out.println("4. Reset Usage");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    System.out.println("Enter units to consume");
                    double units = sc.nextDouble();
                    consumeUnits(units);
                    break;

                case 2:
                    checkRemainingUnits();
                    break;

                case 3:
                    checkUsagePercentage();
                    break;
                case 4:
                    resetUsage();
                    break;
                case 0:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid input");

            }

        }while (choice != 0);

        sc.close();
    }

}


























