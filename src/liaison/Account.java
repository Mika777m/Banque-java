package liaison;

// objet générique
public class Account<T> {

    // 3 attributs nécessaires
    private String owner;
    private double amount;
    private T currency;


    // 1 constructeur
    public Account(String owner, double amount, T currency){
        this.owner = owner;
        this.amount = amount;
        this.currency = currency;
    }


    // 3 méthodes getters pour retourner les attributs dans le constructeur car ces attributs sont privés
    public String getOwner(){
        return owner;
    }

    public double getAmount(){
        return amount;
    }

    public T getCurrency(){
        return currency;
    }


    // 3 autres méthodes pour modifer notre compte
    public void addMoney(int amount){
        this.amount += amount;
    }

    public void removeMoney(int amount){
        this.amount -= amount;
    }

    public void showBalance(){
        System.out.println(getOwner() + ", vous avez actuellement " + amount + " " + currency + " sur votre solde !");
    }

}