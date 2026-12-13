package Exercise_10_Polymorphism;

public class Car implements Vehicle{

    String model;
    int days;

    public Car(String model , int days){
        this.model=model;
        this.days=days;
    }




    @Override
    public double calculateRentalCost() {
        return days*50;
    }

    @Override
    public void displayDetails() {
        System.out.println("Model car: "+model);
        System.out.println("Daily rate: 50$");
        System.out.println("Total cost: "+calculateRentalCost());
    }
}
