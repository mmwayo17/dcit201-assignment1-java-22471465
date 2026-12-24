//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 4

public class PushNotification extends Notification{

    public PushNotification(String recipient, String message){
        super(recipient, message);
    }

    public String getChannel(){
        return "Push";
    };

    public boolean isValidRecipient(){
        String token = this.getRecipient();

        if(token.contains("tok_") && token.length() >= 12){
            return true;
        }

        return false;
    };

    public double getCost(){
        return 0;
    };
}
