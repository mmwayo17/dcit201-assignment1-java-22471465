//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 4

public class EmailNotification extends Notification implements Schedulable{

    public EmailNotification(String recipient, String message){
        super(recipient, message);
    }

    public String getChannel(){
        return "Email";
    };

    public boolean isValidRecipient(){
        String email = this.getRecipient();
        if(email.contains("@") && email.contains(".")){
            if(email.indexOf("@") < email.indexOf(".")){
                return true;
            }
        }

        return false;
    };

    public double getCost(){
        return 0;
    };

    public String schedule(String dateTime){
        return dateTime;
    };
}