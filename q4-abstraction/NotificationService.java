//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 4

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<>();

    public void add(Notification n){
        this.notifications.add(n);
    }

    public void sendAll(){
        double totalCost = 0;
        for(Notification notification: notifications){
            System.out.println(notification.send());
            System.out.println("----------------------\n");
            totalCost += notification.getCost();
        }

        System.out.println("Total Cost: "+ totalCost);
    }

    public void scheduleAll(String dateTime){
        for(Notification notification: notifications){
            if(notification instanceof Schedulable){
                ((Schedulable)notification).schedule(dateTime);
                System.out.println(notification.getChannel()+ " Scheduled for "+ dateTime);
            }
        }
    }
}
