//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 1

public class MoMoWallet{
    private String ownerName;
    final private String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        this.ownerName = ownerName;
        if(phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0'){
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 0."); 
        }

        if(pin.length() != 4){
            throw new IllegalArgumentException("Pin must be 4 digits");
        }
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
    }

    public boolean deposit(double amount){
        if(amount <= 0){
            return false;
        }

        this.balance += amount;
        this.transactionCount ++;
        return true;
    }

    public boolean withdraw(double amount, String pin){
        double newWithDrawnToday = this.withdrawnToday + amount;
        if((pin == this.pin && amount <= this.balance && DAILY_LIMIT >= newWithDrawnToday) && amount > 0){
            this.balance -= amount;
            this.withdrawnToday += amount;
            this.transactionCount ++;
            return true;
        }

        return false;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin){
        if(to == this){
            return false;
        }

        if(to != null){
            boolean hasWithdrawn = withdraw(amount, pin);
            if(hasWithdrawn){
                to.deposit(amount);
                this.transactionCount++;
                return true;
            }
        }

        return false;
    }

    public boolean changePin(String oldPin, String newPin){
        if(newPin.length() == 4 && oldPin == this.pin){
            this.pin = newPin;
            return true;
        }

        return false;
    }

    @Override 
    public String toString() {
        return (
            this.ownerName+ " ("+ this.phoneNumber.substring(0, 3)+"****"+this.phoneNumber.substring(7)+ "): GHS "+ String.format("%.2f",this.balance)
        );
    }
}