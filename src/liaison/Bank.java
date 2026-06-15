package liaison;

public class Bank {

    // 1 attribut
    private String name;

    // 1 constructeur
    public Bank(String Bank){
        this.name = name;
    }

    // 1 méthode pour renvoyer le nom de cette banque , car l'attribut est privé
    public String getName(){
        return name;
    }

    public <T, S> void transfert(Account<T> sourceAccount, Account<S> targetAccount, int amount) {

        if(sourceAccount.getAmount() >= amount){
            // transaction possible
            sourceAccount.removeMoney(amount);
            targetAccount.addMoney(amount);
            System.out.println(sourceAccount.getOwner() + " a envoyé " + amount + " " + sourceAccount.getCurrency() + " à " + targetAccount.getOwner());

        }else {
            System.err.println("Transaction impossible ! " + sourceAccount.getOwner() + " n'a pas les fonds !");
        }
    }
}