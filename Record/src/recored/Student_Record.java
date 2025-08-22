package recored;

import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class Student_Record {
    protected JFrame frame;
    private JTextField textfield;
    private JTextField textfield_1;
    private JTextField textfield_2;
    private JTextField textfield_3;
    private JTextField textfield_4;
    private JTextField textfield_5;
    private JTextField textfield_6;
    private JTextField Searchfield;
    private JTextField textfield_7;

    private DefaultTableModel tableModel;

    private String url = "jdbc:sqlserver://localhost:1433;databaseName=collegeform1;encrypt=true;trustServerCertificate=true";
    private String username = "sa";
    private String password = "Santhu@11";
    private JTable table;
    private JTextField textfield_8;
	private JTextField textfield_9;
	private JTextField textfield_10;
	private JTextField textfield_11;
	private JTextField Searchfield_1;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Student_Record window = new Student_Record();
                    window.frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public Student_Record() {
        initialization();
    }

    private void initialization() {
        frame = new JFrame();
        frame.setBounds(100, 100, 1500, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel newlabel = new JLabel("Student_name");
        newlabel.setBounds(10, 10, 90, 20);
        frame.getContentPane().add(newlabel);

        String[] labels = { "STUDENT_ID", "TELUGU", "HINDI", "ENGLISH", "MATHS", "SCIENCE", "SOCIAL" };
        int i = 0;
        while (i < labels.length) {
            JLabel label = new JLabel(labels[i]);
            label.setBounds(10, 60 + i * 50, 100, 17);
            frame.getContentPane().add(label);
            i++;
        }

        textfield = new JTextField();
        textfield.setBounds(120, 10, 400, 25);
        frame.getContentPane().add(textfield);

        textfield_1 = new JTextField();
        textfield_1.setBounds(120, 60, 400, 25);
        frame.getContentPane().add(textfield_1);

        textfield_2 = new JTextField();
        textfield_2.setBounds(120, 110, 400, 25);
        frame.getContentPane().add(textfield_2);

        textfield_3 = new JTextField();
        textfield_3.setBounds(120, 160, 400, 25);
        frame.getContentPane().add(textfield_3);

        textfield_4 = new JTextField();
        textfield_4.setBounds(120, 210, 400, 25);
        frame.getContentPane().add(textfield_4);

        textfield_5 = new JTextField();
        textfield_5.setBounds(120, 260, 400, 25);
        frame.getContentPane().add(textfield_5);

        textfield_6 = new JTextField();
        textfield_6.setBounds(120, 310, 400, 25);
        frame.getContentPane().add(textfield_6);

        textfield_7 = new JTextField();
        textfield_7.setBounds(120, 360, 400, 25);
        frame.getContentPane().add(textfield_7);

        JButton btnRegister = new JButton("Submit");
        btnRegister.setBounds(200, 410, 100, 25);
        frame.getContentPane().add(btnRegister);

        JButton btnSearch = new JButton("Search id");
        btnSearch.setBounds(455, 445, 100, 25);
        frame.getContentPane().add(btnSearch);

        Searchfield = new JTextField();
        Searchfield.setBounds(46, 445, 380, 25);
        frame.getContentPane().add(Searchfield);

        JLabel newlabel_0 = new JLabel("Student_Record");
        newlabel_0.setBounds(1000, 20, 150, 20);
        frame.getContentPane().add(newlabel_0);

        JLabel newlabel_1 = new JLabel("Total Marks");
        newlabel_1.setBounds(130, 500, 80, 20);
        frame.getContentPane().add(newlabel_1);

        JLabel newlabel_2 = new JLabel(">");
        newlabel_2.setBounds(10, 540, 80, 20);
        frame.getContentPane().add(newlabel_2);

        textfield_8 = new JTextField();
        textfield_8.setBounds(30, 540, 100, 30);
        frame.getContentPane().add(textfield_8);

        JButton btnSearch_1 = new JButton("Search");
        btnSearch_1.setBounds(30, 580, 100, 25);
        frame.getContentPane().add(btnSearch_1);
        
        JLabel newlabel_3 = new JLabel("<");
		newlabel_3.setBounds(180, 540, 80, 20);
		frame.getContentPane().add(newlabel_3);
		
		textfield_9 = new JTextField();
		textfield_9.setBounds(200, 540, 100, 30);
		frame.getContentPane().add(textfield_9);
		
		JButton btnSearch_2 = new JButton("Search");
		btnSearch_2.setBounds(200, 580, 100, 25);
		frame.getContentPane().add(btnSearch_2);
		
		JLabel newlabel_4 = new JLabel("Average");
		newlabel_4.setBounds(400, 500, 80, 20);
		frame.getContentPane().add(newlabel_4);
		
		JLabel newlabel_5 = new JLabel(">");
		newlabel_5.setBounds(360, 540, 80, 20);
		frame.getContentPane().add(newlabel_5);
		
		textfield_10 = new JTextField();
		textfield_10.setBounds(380, 540, 100, 30);
		frame.getContentPane().add(textfield_10);
		
		JButton btnSearch_3 = new JButton("Search");
		btnSearch_3.setBounds(380, 580, 100, 25);
		frame.getContentPane().add(btnSearch_3);
		
		JLabel newlabel_6 = new JLabel("<");
		newlabel_6.setBounds(520, 540, 80, 20);
		frame.getContentPane().add(newlabel_6);
		
		textfield_11 = new JTextField();
		textfield_11.setBounds(540, 540, 100, 30);
		frame.getContentPane().add(textfield_11);
		
		JButton btnSearch_4 = new JButton("Search");
		btnSearch_4.setBounds(540, 580, 100, 25);
		frame.getContentPane().add(btnSearch_4);
		
		JLabel newlabel_7 = new JLabel("id||name||Total||Average");
		newlabel_7.setBounds(97, 647, 150, 20);
		frame.getContentPane().add(newlabel_7);
		
		JButton btnSearch_5 = new JButton("Search");
		btnSearch_5.setBounds(702, 645, 100, 25);
		frame.getContentPane().add(btnSearch_5);
		
		Searchfield_1 = new JTextField();
		Searchfield_1.setBounds(287, 645, 360, 25);
		frame.getContentPane().add(Searchfield_1);

        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(600, 50, 683, 420);
        frame.getContentPane().add(scrollPane);

        // Updated columns with TOTAL
        String[] columnNames = { "STUDENT_NAME", "STUDENT_ID", "TELUGU", "HINDI", "ENGLISH", "MATHS", "SCIENCE", "SOCIAL", "TOTAL","AVERAGE" };
        tableModel.setColumnIdentifiers(columnNames);

     // Submit button
        btnRegister.addActionListener(e -> {
            try (Connection con = DriverManager.getConnection(url, username, password)) {
                String sql = "INSERT INTO records (STUDENT_NAME, STUDENT_ID, TELUGU, HINDI, ENGLISH, MATHS, SCIENCE, SOCIAL) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, textfield.getText());
                pst.setString(2, textfield_1.getText());
                pst.setString(3, textfield_2.getText());
                pst.setString(4, textfield_3.getText());
                pst.setString(5, textfield_4.getText());
                pst.setString(6, textfield_5.getText());
                pst.setString(7, textfield_6.getText());
                pst.setString(8, textfield_7.getText());

                int rows = pst.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(frame, "Record inserted successfully!");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        // Search by ID
        btnSearch.addActionListener(e -> {
            try (Connection con = DriverManager.getConnection(url, username, password)) {
                String sql = "SELECT STUDENT_NAME, STUDENT_ID, TELUGU, HINDI, ENGLISH, MATHS, SCIENCE, SOCIAL, " +
                             "(TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) AS TOTAL, " +
                             "((TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) / 6.0) AS AVERAGE " +
                             "FROM records WHERE STUDENT_ID = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, Searchfield.getText());
                ResultSet rs = pst.executeQuery();

                tableModel.setRowCount(0);
                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getString("STUDENT_NAME"));
                    row.add(rs.getString("STUDENT_ID"));
                    row.add(rs.getInt("TELUGU"));
                    row.add(rs.getInt("HINDI"));
                    row.add(rs.getInt("ENGLISH"));
                    row.add(rs.getInt("MATHS"));
                    row.add(rs.getInt("SCIENCE"));
                    row.add(rs.getInt("SOCIAL"));
                    row.add(rs.getInt("TOTAL"));
                    row.add(rs.getDouble("AVERAGE")); // added average
                    tableModel.addRow(row);
                }

                textfield.setText("");
                textfield_1.setText("");
                textfield_2.setText("");
                textfield_3.setText("");
                textfield_4.setText("");
                textfield_5.setText("");
                textfield_6.setText("");
                textfield_7.setText("");
                Searchfield.setText("");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        // Search by Total Marks > value
        btnSearch_1.addActionListener(e -> {
            try (Connection con = DriverManager.getConnection(url, username, password)) {
                String thresholdStr = ((JTextField) textfield_8).getText().trim();
                if (thresholdStr.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a total marks threshold.");
                    return;
                }

                int threshold = Integer.parseInt(thresholdStr);

                String sql = "SELECT STUDENT_NAME, STUDENT_ID, TELUGU, HINDI, ENGLISH, MATHS, SCIENCE, SOCIAL, " +
                             "(TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) AS TOTAL " +
                             "FROM records " +
                             "WHERE (TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) > ?";

                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, threshold);

                ResultSet rs = pst.executeQuery();
                tableModel.setRowCount(0);

                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getString("STUDENT_NAME"));
                    row.add(rs.getString("STUDENT_ID"));
                    row.add(rs.getInt("TELUGU"));
                    row.add(rs.getInt("HINDI"));
                    row.add(rs.getInt("ENGLISH"));
                    row.add(rs.getInt("MATHS"));
                    row.add(rs.getInt("SCIENCE"));
                    row.add(rs.getInt("SOCIAL"));
                    row.add(rs.getInt("TOTAL"));
                    tableModel.addRow(row);
                }
                textfield_8.setText("");
                } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number for total marks.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });
        
        btnSearch_2.addActionListener(e -> {
            try (Connection con = DriverManager.getConnection(url, username, password)) {
            	textfield_8.setText("");
                String thresholdStr = ((JTextField) textfield_9).getText().trim();
                if (thresholdStr.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a total marks threshold.");
                    return;
                }

                int threshold = Integer.parseInt(thresholdStr);

                String sql = "SELECT STUDENT_NAME, STUDENT_ID, TELUGU, HINDI, ENGLISH, MATHS, SCIENCE, SOCIAL, " +
                             "(TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) AS TOTAL " +
                             "FROM records " +
                             "WHERE (TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) < ?";

                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, threshold);

                ResultSet rs = pst.executeQuery();
                tableModel.setRowCount(0);

                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getString("STUDENT_NAME"));
                    row.add(rs.getString("STUDENT_ID"));
                    row.add(rs.getInt("TELUGU"));
                    row.add(rs.getInt("HINDI"));
                    row.add(rs.getInt("ENGLISH"));
                    row.add(rs.getInt("MATHS"));
                    row.add(rs.getInt("SCIENCE"));
                    row.add(rs.getInt("SOCIAL"));
                    row.add(rs.getInt("TOTAL"));
                    tableModel.addRow(row);
                }
                textfield_9.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number for total marks.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });
        
     // Search by Average Marks > value
        btnSearch_3.addActionListener(e -> {
            try (Connection con = DriverManager.getConnection(url, username, password)) {
            	textfield_9.setText("");
                String avgStr = ((JTextField) textfield_10).getText().trim();
                if (avgStr.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter an average marks threshold.");
                    return;
                }

                double avgThreshold = Double.parseDouble(avgStr);

                String sql = "SELECT STUDENT_NAME, STUDENT_ID, TELUGU, HINDI, ENGLISH, MATHS, SCIENCE, SOCIAL, " +
                             "(TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) AS TOTAL, " +
                             "((TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) / 6.0) AS AVERAGE " +
                             "FROM records " +
                             "WHERE ((TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) / 6.0) > ?";

                PreparedStatement pst = con.prepareStatement(sql);
                pst.setDouble(1, avgThreshold);

                ResultSet rs = pst.executeQuery();
                tableModel.setRowCount(0);

                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getString("STUDENT_NAME"));
                    row.add(rs.getString("STUDENT_ID"));
                    row.add(rs.getInt("TELUGU"));
                    row.add(rs.getInt("HINDI"));
                    row.add(rs.getInt("ENGLISH"));
                    row.add(rs.getInt("MATHS"));
                    row.add(rs.getInt("SCIENCE"));
                    row.add(rs.getInt("SOCIAL"));
                    row.add(rs.getInt("TOTAL"));
                    row.add(rs.getDouble("AVERAGE")); // Added average value
                    tableModel.addRow(row);
                }
                textfield_10.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number for average marks.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });
        
     // Search by Average Marks < value
        btnSearch_4.addActionListener(e -> {
            try (Connection con = DriverManager.getConnection(url, username, password)) {
            	textfield_10.setText("");
                String avgStr = textfield_11.getText().trim(); // FIX: use the correct field
                if (avgStr.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter an average marks threshold.");
                    return;
                }

                double avgThreshold = Double.parseDouble(avgStr);

                String sql = "SELECT STUDENT_NAME, STUDENT_ID, TELUGU, HINDI, ENGLISH, MATHS, SCIENCE, SOCIAL, " +
                             "(TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) AS TOTAL, " +
                             "((TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) / 6.0) AS AVERAGE " +
                             "FROM records " +
                             "WHERE ((TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) / 6.0) < ?";

                PreparedStatement pst = con.prepareStatement(sql);
                pst.setDouble(1, avgThreshold);

                ResultSet rs = pst.executeQuery();
                tableModel.setRowCount(0);

                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getString("STUDENT_NAME"));
                    row.add(rs.getString("STUDENT_ID"));
                    row.add(rs.getInt("TELUGU"));
                    row.add(rs.getInt("HINDI"));
                    row.add(rs.getInt("ENGLISH"));
                    row.add(rs.getInt("MATHS"));
                    row.add(rs.getInt("SCIENCE"));
                    row.add(rs.getInt("SOCIAL"));
                    row.add(rs.getInt("TOTAL"));
                    row.add(rs.getDouble("AVERAGE"));
                    tableModel.addRow(row);
                }
                textfield_11.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number for average marks.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });
        
        btnSearch_5.addActionListener(e -> {
            try (Connection con = DriverManager.getConnection(url, username, password)) {
                textfield_11.setText("");

                String searchText = Searchfield_1.getText().trim();
                if (searchText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please enter a search value.");
                    return;
                }

                String sql = null;
                PreparedStatement pst = null;

                // Auto-detect numeric or text
                if (searchText.matches("\\d+(\\.\\d+)?")) { // number (int or decimal)
                    // First try STUDENT_ID match
                    sql = "SELECT STUDENT_NAME, STUDENT_ID, TELUGU, HINDI, ENGLISH, MATHS, SCIENCE, SOCIAL, " +
                          "(TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) AS TOTAL, " +
                          "((TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL)/6.0) AS AVERAGE " +
                          "FROM records " +
                          "WHERE STUDENT_ID = ? " +
                          "OR (TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) = ? " +
                          "OR ((TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL)/6.0) = ?";

                    pst = con.prepareStatement(sql);
                    double numValue = Double.parseDouble(searchText);
                    pst.setDouble(1, numValue); // ID
                    pst.setDouble(2, numValue); // Total
                    pst.setDouble(3, numValue); // Average
                }
                else {
                    // Name search
                    sql = "SELECT STUDENT_NAME, STUDENT_ID, TELUGU, HINDI, ENGLISH, MATHS, SCIENCE, SOCIAL, " +
                          "(TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL) AS TOTAL, " +
                          "((TELUGU + HINDI + ENGLISH + MATHS + SCIENCE + SOCIAL)/6.0) AS AVERAGE " +
                          "FROM records WHERE STUDENT_NAME LIKE ?";
                    pst = con.prepareStatement(sql);
                    pst.setString(1, "%" + searchText + "%");
                }

                ResultSet rs = pst.executeQuery();
                tableModel.setRowCount(0);

                while (rs.next()) {
                    Vector<Object> row = new Vector<>();
                    row.add(rs.getString("STUDENT_NAME"));
                    row.add(rs.getString("STUDENT_ID"));
                    row.add(rs.getInt("TELUGU"));
                    row.add(rs.getInt("HINDI"));
                    row.add(rs.getInt("ENGLISH"));
                    row.add(rs.getInt("MATHS"));
                    row.add(rs.getInt("SCIENCE"));
                    row.add(rs.getInt("SOCIAL"));
                    row.add(rs.getInt("TOTAL"));
                    row.add(rs.getDouble("AVERAGE"));
                    tableModel.addRow(row);
                }
                Searchfield_1.setText("");

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

    }
}