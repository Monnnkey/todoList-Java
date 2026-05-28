package zadanie;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class todoList {
    private JTextField itemInput;
    private JButton dodajButton;
    private JList list1;
    private JPanel Panel;
    private JLabel numberOfTasks;
    private JButton usuńButton;
    private static DefaultListModel<String> listModel;
        public todoList() {
        listModel = new DefaultListModel<>();
        list1.setModel(listModel);
        dodajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(itemInput.getText().isEmpty()){
                    JOptionPane.showMessageDialog(null,"Pole nie może być puste");
                } else {
                    listModel.addElement(itemInput.getText());
                    numberOfTasks.setText("Liczba zadań: "+(listModel.size()));
                }
            }
        });
            list1.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    super.mouseClicked(e);
                    if(listModel.size()>0){
                        listModel.remove(list1.getSelectedIndex());
                        numberOfTasks.setText("Liczba zadań: "+(listModel.size()));
                    }
                }
            });
        }

    public static void main(String[] args) {
        JFrame frame = new JFrame("ShoppingListApp");
        frame.setContentPane(new todoList().Panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
