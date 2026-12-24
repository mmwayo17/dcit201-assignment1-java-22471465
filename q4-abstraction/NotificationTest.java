//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 4

public class NotificationTest {
    
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        EmailNotification email = new EmailNotification("kofi@gmail.com", "I have no mouth but i must screem.");
        PushNotification push = new PushNotification("tok_kofi12378956", "I'm just a man.");
        SmsNotification sms = new SmsNotification("0244758925", "You have zero ghana cedis in your account.");

        EmailNotification email1 = new EmailNotification("Yussif.gmail@com", "When does a man become a monster.");
        SmsNotification sms1 = new SmsNotification("057832678", "You have thirty-three ghana cedis in your account, so you are not broke but you are not rich either. I am runnig out of things to say. peanuts. Surely after this sentence we would have pass 160 characters right? have a nice day.");

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(email1);
        service.add(sms1);

        service.sendAll();
        service.scheduleAll("2020-12-25");

        //Notification notification = new Notification("kofi", "He is a boy.");
    }
}
