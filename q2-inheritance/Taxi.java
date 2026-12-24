//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 2

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean airConditioned){
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override 
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        if(airConditioned){
            return fare + fare*0.20;
        }

        return fare;
    }

    @Override 
    public String getDetails(){
        return super.getDetails() + " | Has air condition: " + this.airConditioned;
    }

    /*
    @Override 
    public String getRegistrationNumber(){
        return "I'm overriding.";
    }
    */
}
