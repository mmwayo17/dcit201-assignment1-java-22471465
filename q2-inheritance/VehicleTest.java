//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Trotro trotro = new Trotro("TR-1234-56", 12, 5, "Madina");
        Taxi taxi = new Taxi("TA-5694-46", 6, true);
        IntercityBus bus = new IntercityBus("TR-1234-56", 20, 4, "Wayo Buses");
        VipBus vipBus = new VipBus("VB-4395-27", 25, 8, "Greyhound", true);

        Vehicle[] vehicles = {trotro, taxi, bus, vipBus};

        System.out.println("Vehicle Details And Fares: ");
        for(int i=0; i<vehicles.length; i++){
            System.out.println("Details: "+ vehicles[i].getDetails());
            System.out.println("Fare: "+ vehicles[i].calculateFare(20));
            System.out.println("------------------------------\n");
        }
    }
}
