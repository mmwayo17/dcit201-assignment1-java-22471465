public class PayrollTest {

    public static void main(String[] args) {
        HourlyEmployee HEmployee = new HourlyEmployee("Kofi Someguy", "HE-200", 100, 20);
        CommissionEmployee CEmployee = new CommissionEmployee("Issah Tairu", "CE-360", 5000, 10, 0.25);
        Intern intern = new Intern("Ama Isagirl", "IE-003");

        Employee[] employees = {HEmployee, CEmployee, intern};

        for(int i=0; i < employees.length; i++){
            System.out.println(employees[i]);
            System.out.println("----------------------------------");
        }

        Payroll payroll = new Payroll();
        System.out.println("Total Payroll: "+ payroll.totalPayroll(employees));

        System.out.println("Bonus 1: "+ payroll.calculateBonus(intern));
        System.out.println("Bonus 2: "+ payroll.calculateBonus(intern, 0.2));
        System.out.println();

        System.out.println(HEmployee.getName()+ ": "+ payroll.describe(HEmployee));
        System.out.println(CEmployee.getName()+ ": "+ payroll.describe(CEmployee));
        System.out.println(intern.getName()+ ": "+ payroll.describe(intern));
    }

}
