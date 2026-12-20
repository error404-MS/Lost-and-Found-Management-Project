
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class FrameSample extends JFrame implements ActionListener
{
    private JPanel panel;

    private JLabel lb, lb2, lb3, lb4, lb5, lb6, lb7;
    private JLabel lb8, lb9, lb10, lb11, lb50;

    private JTextField tf1, tf2, tf3, tf4;

    private JTextArea ta;

    private JComboBox combo1;

    // Added Radio Buttons and Check Box
    private JRadioButton rbLost, rbFound;
    private ButtonGroup typeGroup;
    private JCheckBox cbConfirm;

    private JButton bt1, bt2, bt3;

    private JTable table;
    private DefaultTableModel model;

    private JScrollPane scroll;

    private Color c1, c2, c3;
    private Font f1, f2;

    private Entity entity;

    private int id = 1;
    private ImageIcon img;
    // Constructor
    public FrameSample()
    {
        super("FindIt - Lost & Found Management System");

        super.setBounds(100, 30, 1250, 850);
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel();
        panel.setLayout(null);

        // Updated Color Combination
        c1 = new Color(240, 248, 247);
        c2 = new Color(24, 70, 82);
        c3 = new Color(255, 255, 255);

        panel.setBackground(c1);

        f1 = new Font("Cambria", Font.BOLD, 18);
        f2 = new Font("Cambria", Font.BOLD, 25);

        entity = new Entity();

        // Main heading
        lb = new JLabel("FindIt");
        lb.setBounds(30, 10, 250, 45);
        lb.setFont(new Font("Cambria", Font.BOLD, 32));
        lb.setForeground(c2);
        panel.add(lb);

        lb2 = new JLabel("Lost & Found Management System");
        lb2.setBounds(30, 55, 500, 30);
        lb2.setFont(f1);
        lb2.setForeground(Color.GRAY);
        panel.add(lb2);

        // Statistics
        lb3 = new JLabel("TOTAL ITEMS: 0");
        lb3.setBounds(30, 100, 250, 45);
        lb3.setFont(f1);
        lb3.setOpaque(true);
        lb3.setBackground(c3);
        lb3.setForeground(c2);
        panel.add(lb3);

        lb4 = new JLabel("LOST ITEMS: 0");
        lb4.setBounds(300, 100, 250, 45);
        lb4.setFont(f1);
        lb4.setOpaque(true);
        lb4.setBackground(new Color(255, 235, 226));
        lb4.setForeground(new Color(170, 75, 60));
        panel.add(lb4);

        lb5 = new JLabel("FOUND ITEMS: 0");
        lb5.setBounds(570, 100, 250, 45);
        lb5.setFont(f1);
        lb5.setOpaque(true);
        lb5.setBackground(new Color(225, 235, 250));
        lb5.setForeground(new Color(45, 85, 135));
        panel.add(lb5);

        // Input form heading
        lb6 = new JLabel("REPORT AN ITEM");
        lb6.setBounds(30, 175, 350, 35);
        lb6.setFont(f2);
        lb6.setForeground(c2);
        panel.add(lb6);

        // Item Name
        lb7 = new JLabel("Item Name:");
        lb7.setBounds(30, 225, 150, 30);
        lb7.setFont(f1);
        panel.add(lb7);

        tf1 = new JTextField();
        tf1.setBounds(180, 225, 230, 35);
        tf1.setFont(f1);
        panel.add(tf1);

        // Category
        lb8 = new JLabel("Category:");
        lb8.setBounds(30, 280, 150, 30);
        lb8.setFont(f1);
        panel.add(lb8);

        String category[] = {
            "Select Category",
            "Electronics",
            "Personal Belongings",
            "Documents",
            "Accessories",
            "Books",
            "Others"
        };

        combo1 = new JComboBox(category);
        combo1.setBounds(180, 280, 230, 35);
        combo1.setFont(f1);
        panel.add(combo1);

        // Item Type - Radio Buttons
        lb9 = new JLabel("Item Type:");
        lb9.setBounds(30, 335, 150, 30);
        lb9.setFont(f1);
        panel.add(lb9);

        rbLost = new JRadioButton("Lost");
        rbLost.setBounds(180, 335, 100, 35);
        rbLost.setFont(f1);
        rbLost.setBackground(c1);
        panel.add(rbLost);

        rbFound = new JRadioButton("Found");
        rbFound.setBounds(285, 335, 110, 35);
        rbFound.setFont(f1);
        rbFound.setBackground(c1);
        panel.add(rbFound);

        typeGroup = new ButtonGroup();
        typeGroup.add(rbLost);
        typeGroup.add(rbFound);

        // Location
        lb10 = new JLabel("Location:");
        lb10.setBounds(30, 390, 150, 30);
        lb10.setFont(f1);
        panel.add(lb10);

        tf2 = new JTextField();
        tf2.setBounds(180, 390, 230, 35);
        tf2.setFont(f1);
        panel.add(tf2);

        // Date
        lb11 = new JLabel("Date (YYYY-MM-DD):");
        lb11.setBounds(30, 445, 180, 30);
        lb11.setFont(new Font("Cambria", Font.BOLD, 16));
        panel.add(lb11);

        tf3 = new JTextField();
        tf3.setBounds(210, 445, 200, 35);
        tf3.setFont(f1);
        panel.add(tf3);

        // Description
        JLabel lb12 = new JLabel("Description:");
        lb12.setBounds(30, 500, 150, 30);
        lb12.setFont(f1);
        panel.add(lb12);

        ta = new JTextArea();
        ta.setFont(f1);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);

        JScrollPane areaScroll = new JScrollPane(ta);
        areaScroll.setBounds(180, 500, 230, 100);
        panel.add(areaScroll);

        // Confirmation Check Box
        cbConfirm = new JCheckBox(
            "I confirm the details are accurate"
        );
        cbConfirm.setBounds(30, 610, 390, 30);
        cbConfirm.setFont(new Font("Cambria", Font.PLAIN, 15));
        cbConfirm.setBackground(c1);
        panel.add(cbConfirm);

        // Save button
        bt1 = new JButton("Save Item");
        bt1.setBounds(30, 650, 120, 45);
        bt1.setFont(f1);
        bt1.setBackground(c2);
        bt1.setForeground(Color.WHITE);
        panel.add(bt1);
        bt1.addActionListener(this);

        // Delete button
        bt2 = new JButton("Delete Selected");
        bt2.setBounds(160, 650, 180, 45);
        bt2.setFont(new Font("Cambria", Font.BOLD, 16));
        bt2.setBackground(Color.RED);
        bt2.setForeground(Color.WHITE);
        panel.add(bt2);
        bt2.addActionListener(this);

        // Clear button
        bt3 = new JButton("Clear");
        bt3.setBounds(350, 650, 90, 45);
        bt3.setFont(f1);
        panel.add(bt3);
        bt3.addActionListener(this);

        // JTable heading
        JLabel lb13 = new JLabel("SAVED ITEMS");
        lb13.setBounds(470, 175, 300, 35);
        lb13.setFont(f2);
        lb13.setForeground(c2);
        panel.add(lb13);

        // JTable
        String column[] = {
            "ID", "Item Name", "Category",
            "Type", "Location", "Date"
        };

        model = new DefaultTableModel(column, 0)
        {
            public boolean isCellEditable(int row, int column)
            {
                return false;
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Cambria", Font.PLAIN, 14));
        table.setRowHeight(30);

        table.getTableHeader().setFont(f1);
        table.getTableHeader().setBackground(c2);
        table.getTableHeader().setForeground(Color.WHITE);

        scroll = new JScrollPane(table);
        scroll.setBounds(470, 220, 740, 450);
        panel.add(scroll);

        // File loading when application starts
        showInfo();

        // Close button
        JButton btClose = new JButton("Close");
        btClose.setBounds(1090, 760, 120, 30);
        btClose.setFont(f1);
        btClose.setBackground(Color.RED);
        btClose.setForeground(Color.WHITE);
        panel.add(btClose);
        btClose.addActionListener(e -> dispose());
		
        img = new ImageIcon("aiubcc.png");
		lb50 = new JLabel(img);
		lb50.setBounds(0, 0, 1250, 850); //(x,y,width,height)
		panel.add(lb50);

        // Add panel
        super.add(panel);
    }

    // ActionListener
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == bt1)
        {
            saveItem();
        }

        if(ae.getSource() == bt2)
        {
            deleteItem();
        }

        if(ae.getSource() == bt3)
        {
            clearForm();
        }
    }

    // Insert operation
    private void saveItem()
    {
        String name, category, type;
        String location, date, description;

        name = tf1.getText().trim();
        category = combo1.getSelectedItem().toString();

        // Get selected radio button value
        if(rbLost.isSelected())
        {
            type = "Lost";
        }
        else if(rbFound.isSelected())
        {
            type = "Found";
        }
        else
        {
            type = "Select Type";
        }

        location = tf2.getText().trim();
        date = tf3.getText().trim();
        description = ta.getText().trim();

        if(name.isEmpty() ||
           location.isEmpty() ||
           date.isEmpty() ||
           category.equals("Select Category") ||
           type.equals("Select Type") ||
           !cbConfirm.isSelected())
        {
            JOptionPane.showMessageDialog(
                this,
                "Please fill up all required fields and confirm the details"
            );
            return;
        }

        if(name.contains("|") || category.contains("|") ||
           location.contains("|") || description.contains("|"))
        {
            JOptionPane.showMessageDialog(
                this, "Please do not use the | symbol"
            );
            return;
        }

        if(!date.matches("\\d{4}-\\d{2}-\\d{2}"))
        {
            JOptionPane.showMessageDialog(
                this, "Enter date in YYYY-MM-DD format"
            );
            return;
        }

        try
        {
            java.time.LocalDate.parse(date);
        }
        catch(Exception ex)
        {
            JOptionPane.showMessageDialog(this, "Invalid date");
            return;
        }

        String itemID = String.format("LF%03d", id++);

        Item obj;

        // Polymorphism
        if(type.equals("Lost"))
        {
            obj = new LostItem(itemID, name, category,
                               location, date, description);
        }
        else
        {
            obj = new FoundItem(itemID, name, category,
                                location, date, description);
        }

        entity.insertInfo(obj);

        JOptionPane.showMessageDialog(
            this, "Item saved successfully!"
        );

        showInfo();
        clearForm();
    }

    // Display saved information in JTable
    private void showInfo()
    {
        try
        {
            model.setRowCount(0);

            File file = new File("items.txt");

            if(file.exists())
            {
                BufferedReader br = new BufferedReader(
                    new FileReader(file)
                );

                String line;

                while((line = br.readLine()) != null)
                {
                    String data[] = line.split("\\|", -1);

                    if(data.length == 7)
                    {
                        model.addRow(new Object[]{
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4],
                            data[5]
                        });

                        // Keep ID unique after restarting
                        try
                        {
                            int number = Integer.parseInt(
                                data[0].substring(2)
                            );

                            if(number >= id)
                            {
                                id = number + 1;
                            }
                        }
                        catch(Exception ex)
                        {
                            // Ignore invalid ID format
                        }
                    }
                }

                br.close();
            }

            updateStatistics();
        }
        catch(IOException ie)
        {
            JOptionPane.showMessageDialog(this, "File reading error");
        }
    }

    // Delete operation
    private void deleteItem()
    {
        int row = table.getSelectedRow();

        if(row == -1)
        {
            JOptionPane.showMessageDialog(
                this, "Please select an item from JTable"
            );
            return;
        }

        String itemID = model.getValueAt(row, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this item?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if(confirm == JOptionPane.YES_OPTION)
        {
            entity.deleteInfo(itemID);

            JOptionPane.showMessageDialog(
                this, "Item deleted successfully!"
            );

            showInfo();
        }
    }

    // Dashboard statistics
    private void updateStatistics()
    {
        int total = model.getRowCount();
        int lost = 0;
        int found = 0;

        for(int i = 0; i < total; i++)
        {
            String type = model.getValueAt(i, 3).toString();

            if(type.equals("Lost"))
            {
                lost++;
            }
            else if(type.equals("Found"))
            {
                found++;
            }
        }

        lb3.setText("TOTAL ITEMS: " + total);
        lb4.setText("LOST ITEMS: " + lost);
        lb5.setText("FOUND ITEMS: " + found);
    }

    // Clear input fields
    private void clearForm()
    {
        tf1.setText("");
        combo1.setSelectedIndex(0);

        // Clear radio button selection
        typeGroup.clearSelection();

        // Clear checkbox
        cbConfirm.setSelected(false);

        tf2.setText("");
        tf3.setText("");
        ta.setText("");

        table.clearSelection();
    }
}
