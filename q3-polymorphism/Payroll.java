//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 3

public class Payroll {
    
    public static  double totalPayroll(Employee[] staff){
        double totalpay = 0;

        for(int i=0; i<staff.length; i++){
            totalpay += staff[i].calculatePay();
        }

        return totalpay;
    }

    public static double calculateBonus(Employee e){
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent){
        return e.calculatePay() * percent;
    }

    public static String describe(Employee e){
        if(e instanceof HourlyEmployee){
            return String.valueOf(((HourlyEmployee)e).getHoursWorked());
        }else if(e instanceof CommissionEmployee){
            return String.valueOf(((CommissionEmployee)e).getSales());
        }else{
            return "Is on a fixed salary";
        }
    }
}
