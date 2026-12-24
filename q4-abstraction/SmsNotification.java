//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 4

public class SmsNotification extends Notification implements Schedulable{
    public SmsNotification(String recipient, String message){
        super(recipient, message);
    }

    public String getChannel(){
        return "SMS";
    };

    public boolean isValidRecipient(){
        String recipient = this.getRecipient();
        if(recipient.length() == 10 && recipient.charAt(0) == '0'){
            return true;
        }

        return false;
    };

    public double getCost(){
        return ((int)(this.getMessage().length() / 160) * 0.05);
    };

    public String schedule(String dateTime){
        return dateTime;
    };
}
