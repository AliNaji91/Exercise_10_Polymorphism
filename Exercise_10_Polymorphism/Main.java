package Exercise_10_Polymorphism;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        ArrayList<Vehicle> rentedVehicle = new ArrayList<>();
        int userInput = 9;
        System.out.println("Welcome....");
        while (userInput!=0){
            System.out.println("Enter number:");
            System.out.println("1.Car. \n2.Bike. \n3.Truck. \n4.Display all rented vehicle.\n0.Exit");
            userInput = input.nextInt();

            switch (userInput){
                case 1:
                    System.out.println("Input model:");
                    String clean1 = input.nextLine();
                    String model = input.nextLine();
                    System.out.println("Input rental days:");
                    int days = input.nextInt();
                    rentedVehicle.add(new Car(model,days));
                    System.out.println("Done...");
                    break;
                case 2:
                    System.out.println("Input Brand:");
                    String clean2 = input.nextLine();
                    String brand = input.nextLine();
                    System.out.println("Input rental hours:");
                    int hours = input.nextInt();
                    rentedVehicle.add(new Bike(brand,hours));
                    break;
                case 3:
                    System.out.println("Input Type:");
                    String clean3 = input.nextLine();
                    String type = input.nextLine();
                    System.out.println("Input rental Weeks:");
                    int week = input.nextInt();
                    rentedVehicle.add(new Truck(type,week));
                    break;
                case 4:
                    if (rentedVehicle.isEmpty()){
                        System.out.println("You dont have rented for now");
                    }else {
                        for (Vehicle v :rentedVehicle) {
                        v.displayDetails();
                        System.out.println("------------");
                        }
                    }
                    break;
                case 0:
                    System.out.println("Thank you.");
                    break;
                default:
                    System.out.println("Sorry wrong number , choose again");

            }
        }
    }
}
