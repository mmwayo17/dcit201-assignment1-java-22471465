//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 3

public class Intern extends Employee{
    final double stipend = 1500;

    public Intern(String name, String staffId){
        super(name, staffId, 1500);
    }

    @Override
    public String getRole() {
        return "intern";
    }
}
