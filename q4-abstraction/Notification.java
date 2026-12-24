//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 4

public abstract class Notification {
    private final String recipient;
    private String message;

    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public String getRecipient() {
        return recipient;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send(){
        String message = (this.getMessage().length() > 30 )?(this.getMessage().substring(0, 30)+"..."):this.getMessage();
        if(!this.isValidRecipient()){
            return "Failed to send message.";
        }

        return ("Channel: "+ this.getChannel()+ 
        " | Recipient: "+ this.getRecipient()+ 
        " | Message: "+ message+
        " | Cost: "+ this.getCost()
    );
    }
}
