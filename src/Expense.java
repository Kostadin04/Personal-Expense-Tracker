import jdk.jfr.Category;

public class Expense {
    private String ExpenseName;//ime na razhoda
    private double amount;// cena na razhoda
    private String category;// kategoriq na razhoda


    //Suzdavane na konstruktor
    public Expense(String ExpenseName, double amount, String category){
        this.ExpenseName = ExpenseName;
        this.amount = amount;
        this.category = category;
    }
    //Getteri

    public String getExpenseName(){
        return ExpenseName;
    }
    public double getAmount(){
        return amount;
    }

    public String getCategory(){
        return category;
    }

    //metod za vrushtane na tekstovo predstawqne na razhoda

    @Override
    public String toString(){
        return ExpenseName + "-" + String.format("%.2f", amount) + "EURO ("+category+")";
    }

}
