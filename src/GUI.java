import javax.swing.*;
import java.awt.*;

//suzdavane na grafichen interfeis i nasledqvame JFrame koito e osnoven prozorec v Swing
public class GUI extends JFrame{

    //obekt za upravlenie na razhodite
    private ExpenseManager manager= new ExpenseManager();

    //poleta za vuvejdane na danni
    private JTextField descriptionField = new JTextField(10);
    private JTextField amountField = new JTextField(6);

    //Padashto menu
    private JComboBox<String> categoryBox = new JComboBox<>(new String[]{"Храна", "Транспорт", "Сметки", "Развлечение"});

    //Model za spisuk
    private DefaultListModel<Expense> listModel = new DefaultListModel<>();

    //Vizualen spisuk s razhodi
    private JList<Expense> expenseList = new JList<>(listModel);

    //Etiket za obshta suma
    private JLabel totalLabel = new JLabel("Общо 0.00 EURO");

    //Konstruktor
    public GUI(){

        //Zaglavie na prozoreca
        setTitle("Мениджър на личните разходи");

        //размер на прозореца
        setSize(700,500);

        //Zatvarqne na prozorec
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Centrirane na prozorec
        setLocationRelativeTo(null);

        //podrejdane

        setLayout(new BorderLayout());

        //Dobavqne na paneli
        add(createInputPanel(), BorderLayout.NORTH);
        add(new JScrollPane(expenseList), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);
    }

    //Suzdavame panel za vuvejdane na danni
    private JPanel createInputPanel() {
        JPanel panel = new JPanel();

        panel.add(new JLabel("Име на разход:"));
        panel.add(descriptionField);

        panel.add(new JLabel("Сума:"));
        panel.add(amountField);

        panel.add(new JLabel("Категория:"));
        panel.add(categoryBox);

        JButton addButton = new JButton("Добави");
        panel.add(addButton);

        // Събитие при натискане на бутона
        addButton.addActionListener(e -> addExpense());

        return panel;
    }
      //Dolen Panel za obsha suma
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel();

        JButton removeButton = new JButton("Изтрий избрания");
        panel.add(removeButton);
        panel.add(totalLabel);

        // Събитие при натискане на бутона
        removeButton.addActionListener(e -> removeExpense());

        return panel;
    }
    private void addExpense() {
        try {
            String description = descriptionField.getText();
            double amount = Double.parseDouble(amountField.getText());
            String category = (String) categoryBox.getSelectedItem();

            Expense expense = new Expense(description, amount, category);
            manager.addExpense(expense);
            listModel.addElement(expense);

            updateTotal();

            // Изчистване на полетата
            descriptionField.setText("");
            amountField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Моля, въведете валидна сума!",
                    "Грешка",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    //premahvane na razhod
    private void removeExpense(){
        int index = expenseList.getSelectedIndex();

        if(index != -1){
            manager.removeExpense(index);
            listModel.remove(index);
            updateTotal();
        }else{
            JOptionPane.showMessageDialog(this,"Изберете разход за изтриване!","Предупреждение", JOptionPane.WARNING_MESSAGE);


        }
    }
    //obnovqvane na obshtata suma
    private void updateTotal(){
        double total = manager.getTotalExpenses();
        totalLabel.setText(String.format("Общо: %.2f EURO", total));
    }

}