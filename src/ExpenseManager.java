import java.util.ArrayList;

//upravlenie na spisuka
public class ExpenseManager {
//spisuk na vichki razhodi
    private ArrayList<Expense> expenses;

    //konstruktor na spisuka
    public ExpenseManager(){
        expenses = new ArrayList<>();
    }

    //dobavqme nov razhod v spisuka
    public void addExpense(Expense expense){
        expenses.add(expense);
    }

    //premahvane na razhod
    public void removeExpense(int index){
        if(index >= 0 && index < expenses.size()){
            expenses.remove(index);
        }
    }

    //obshta suma na vsichki razhodi

    public double getTotalExpenses(){
        double sum=0;
        for(int i=0;i<expenses.size();i++)
        {
            sum=sum+expenses.get(i).getAmount();
        }
        return sum;
    }
    //getter za spisuk s razhodi
    public ArrayList<Expense> getExpenses(){
        return expenses;
    }
}
