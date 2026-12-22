//Name: Wayo Seini Mbiganso Munkaila  ID: 22471465 Question 1

public class WalletTest {
    public static void main(String[] args){
        MoMoWallet wallet1 = new MoMoWallet("Elizabeth Sey", "0543328765", "2255");
        MoMoWallet wallet2 = new MoMoWallet("James Ohene", "0244778924", "5467");

        System.out.println("Valid Deposit:");
        System.out.println(wallet1.deposit(10000)? "Deposit Successfull": "Deposit Unsuccessfull");
        System.out.println("________________________________\n");

        System.out.println("Invalid Deposit:");
        System.out.println(wallet2.deposit(-200)? "Deposit Successfull": "Deposit Unsuccessfull");
        System.out.println("________________________________\n");

        System.out.println("Withdrawal With wrong pin: ");
        System.out.println(wallet1.withdraw(300, "3390"));
        System.out.println("________________________________\n");

        System.out.println("Successful Withdrawal: ");
        System.out.println(wallet1.withdraw(200, "2255"));
        System.out.println("________________________________\n");

        System.out.println("Withdrawal Larger Than Balance: ");
        System.out.println(wallet1.withdraw(20000, "2255"));
        System.out.println("________________________________\n");

        System.out.println("Withdrawal That Breaks Daily Limit: ");
        System.out.println(wallet1.withdraw(5000, "2255"));
        System.out.println("________________________________\n");

        System.out.println("Pin Change: ");
        System.out.println(wallet1.changePin("2255", "3377"));
        System.out.println("________________________________\n");

        System.out.println("Invalid Phone Number: ");
        try{
            MoMoWallet wallet3 = new MoMoWallet("Kofi Someway", "+223 54678910", "2026");
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
            System.out.println("________________________________\n");
        }
        

        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}
