package Exercise_10_Polymorphism;


public class Truck implements Vehicle{

    String type;
    int week;

    public Truck(String type,int week){
        this.type=type;
        this.week=week;
    }


    @Override
    public double calculateRentalCost() {
        return week*500;
    }

    @Override
    public void displayDetails() {
        System.out.println("Type truck: "+type);
        System.out.println("Weekly rate: 500$");
        System.out.println("Total cost: "+calculateRentalCost());
    }
}
