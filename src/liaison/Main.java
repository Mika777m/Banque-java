package liaison;

public class Main {
    public static void main(String[] args) {

        // Instanciation de 2 comptes bancaires
        Account myAccount = new Account("Mika", 20000, '$');
        myAccount.addMoney(2500);
        myAccount.removeMoney(1500);
        myAccount.showBalance();

        Account otherAccount = new Account("Elon", 1000, "dollars");
        otherAccount.showBalance();

        // Instanciation de la banque
        Bank bank = new Bank("JPMorgan");
        bank.transfert(myAccount, otherAccount, 2000);

        myAccount.showBalance();
        otherAccount.showBalance();

    }
}