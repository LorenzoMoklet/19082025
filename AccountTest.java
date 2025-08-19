public class AccountTest {
    public static void main(String[] args) {
        SavingAcount sa0001 = new SavingAcount();
        sa0001.balance = 10000;
        sa0001.name = "Budi";
        sa0001.displayCustomer();

        SavingAcount sa0002 = new SavingAcount();
        sa0002.balance = 20000;
        sa0002.name = "Siti";
        sa0002.displayCustomer();   
    }
}
