//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 3

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary){
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay(){
        return this.monthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString() {
        return "ID: "+ this.staffId+ " | Name: "+ this.name+ " | Role: "+ this.getRole()+ " | Pay: "+ this.calculatePay();
    }
}
