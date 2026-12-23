//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 3

public class HourlyEmployee extends Employee{
    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String name, String staffId,  double hourlyRate, int hoursWorked){
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public int getHoursWorked(){
        return this.hoursWorked;
    }

    @Override
    public double calculatePay() {
        if(hoursWorked <= 160){
            return this.hourlyRate * this.hoursWorked;
        }
        
        return this.hourlyRate * 1.5 * (this.hoursWorked-160);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
