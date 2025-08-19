public class AccountTest {
    public static void main(String[] args) {
        System.out.println("======================");
        SavingAccount sa0001 = new SavingAccount();
        sa0001.balance = 1000;
        sa0001.nama = "elzhar";
        sa0001.interestRate = 0.01;
        sa0001.displayCustomer();
        System.out.println("======================");

        SavingAccount sa0002 = new SavingAccount();
        sa0002.balance = 3000;
        sa0002.nama = "ararya";
        sa0002.interestRate = 0.05;
        sa0002.displayCustomer();
        System.out.println("======================");

        SavingAccount sa0003 = new SavingAccount();
        sa0003.balance = 15000;
        sa0003.nama = "adam";
        sa0003.interestRate = 0.07;
        sa0003.displayCustomer();
        System.out.println("======================");


        
    }
}
  

