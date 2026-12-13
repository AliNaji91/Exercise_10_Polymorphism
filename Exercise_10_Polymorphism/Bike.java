package Exercise_10_Polymorphism;

public class Bike implements Vehicle{

    String brand;
    int hour;

    public Bike(String brand,int hour){
        this.brand=brand;
        this.hour=hour;
    }


    @Override
    public double calculateRentalCost() {
        return hour*10;
    }

    @Override
    public void displayDetails() {
        System.out.println("Brand bike: "+brand);
        System.out.println("Hourly rate: 10$");
        System.out.println("Total cost: "+calculateRentalCost());
    }
}
