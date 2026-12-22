public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public String getDetails() {
        return super.getDetails()+ " | Wifi Available: " + this.hasWifi;
    }
}
