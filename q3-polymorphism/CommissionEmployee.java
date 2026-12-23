//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 3

public class CommissionEmployee extends Employee{
    private int sales;
    private double commisionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, int sales, double commisionRate){
        super(name, staffId, baseSalary);
        this.sales = sales;
        this.commisionRate = commisionRate;
    }

    public int getSales(){
        return this.sales;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + this.sales*this.commisionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
