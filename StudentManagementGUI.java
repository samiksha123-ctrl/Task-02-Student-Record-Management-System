import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementGUI extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField marksField;
    private JTextField searchField;

    private JTable table;
    private DefaultTableModel model;

    private JLabel totalLabel;

    private StudentManager manager = new StudentManager();

    public StudentManagementGUI() {

        setTitle("Student Record Management System");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(25, 25, 35));
        setLayout(null);

        JLabel title = new JLabel("Student Record Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBounds(250, 20, 500, 40);
        add(title);

        JLabel idLabel = new JLabel("Student ID");
        idLabel.setForeground(Color.WHITE);
        idLabel.setBounds(40, 90, 100, 25);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(40, 115, 250, 35);
        add(idField);

        JLabel nameLabel = new JLabel("Student Name");
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setBounds(40, 160, 120, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(40, 185, 250, 35);
        add(nameField);

        JLabel marksLabel = new JLabel("Marks");
        marksLabel.setForeground(Color.WHITE);
        marksLabel.setBounds(40, 230, 100, 25);
        add(marksLabel);

        marksField = new JTextField();
        marksField.setBounds(40, 255, 250, 35);
        add(marksField);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(40, 320, 110, 40);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(180, 320, 110, 40);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(40, 380, 110, 40);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(180, 380, 110, 40);

        add(addBtn);
        add(updateBtn);
        add(deleteBtn);
        add(clearBtn);

        searchField = new JTextField();
        searchField.setBounds(350, 90, 220, 35);
        add(searchField);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(590, 90, 100, 35);
        add(searchBtn);

        model = new DefaultTableModel(
                new String[]{"ID", "Name", "Marks"}, 0);

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(350, 150, 530, 300);
        add(scrollPane);

        totalLabel = new JLabel("Total Students : 0");
        totalLabel.setForeground(Color.WHITE);
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        totalLabel.setBounds(350, 470, 250, 30);
        add(totalLabel);

        addBtn.addActionListener(e -> addStudent());

        updateBtn.addActionListener(e -> updateStudent());

        deleteBtn.addActionListener(e -> deleteStudent());

        clearBtn.addActionListener(e -> clearFields());

        searchBtn.addActionListener(e -> searchStudent());

        table.getSelectionModel().addListSelectionListener(e -> {

            int row = table.getSelectedRow();

            if (row >= 0) {

                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                marksField.setText(model.getValueAt(row, 2).toString());
            }
        });

        setVisible(true);
    }

    private void addStudent() {

        int id = Integer.parseInt(idField.getText());
        String name = nameField.getText();
        double marks = Double.parseDouble(marksField.getText());

        Student student = new Student(id, name, marks);

        manager.addStudent(student);

        model.addRow(new Object[]{
                id,
                name,
                marks
        });

        updateCount();
        clearFields();
    }

    private void updateStudent() {

        int row = table.getSelectedRow();

        if (row >= 0) {

            model.setValueAt(idField.getText(), row, 0);
            model.setValueAt(nameField.getText(), row, 1);
            model.setValueAt(marksField.getText(), row, 2);
        }
    }

    private void deleteStudent() {

        int row = table.getSelectedRow();

        if (row >= 0) {

            int id = Integer.parseInt(
                    model.getValueAt(row, 0).toString());

            manager.deleteStudent(id);

            model.removeRow(row);

            updateCount();
        }
    }

    private void searchStudent() {

        int id = Integer.parseInt(searchField.getText());

        Student student = manager.searchStudent(id);

        if (student != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Found\n\nName : "
                            + student.getName()
                            + "\nMarks : "
                            + student.getMarks()
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Not Found"
            );
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        marksField.setText("");
    }

    private void updateCount() {

        totalLabel.setText(
                "Total Students : "
                        + model.getRowCount()
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                StudentManagementGUI::new
        );
    }
}