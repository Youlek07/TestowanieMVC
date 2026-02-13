package main;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class View extends JFrame {

    private DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"ID", "Treść", "Wykonane"}, 0) {
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            return switch (columnIndex) {
                case 0 -> Integer.class;
                case 1 -> String.class;
                case 2 -> Boolean.class;
                default -> Object.class;
            };
        }

        @Override
        public boolean isCellEditable(int row, int col) {
            return col == 2;
        }
    };

    public JTable tabela = new JTable(tableModel);

    private JTextField noweZadanieField = new JTextField(15);
    private JButton dodajBtn = new JButton("Dodaj");
    private JButton usunBtn = new JButton("Usuń");

    public View() {
        super("Lista To-Do (z bazą danych)");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(650, 350);

        Font fontTabela = new Font("Segoe UI", Font.PLAIN, 14);
        Font fontPrzyciski = new Font("Segoe UI", Font.BOLD, 14);

        tabela.setFont(fontTabela);
        tabela.setRowHeight(24);
        tabela.getTableHeader().setFont(fontPrzyciski);
        tabela.setAutoCreateRowSorter(true);

        noweZadanieField.setFont(fontPrzyciski);
        dodajBtn.setFont(fontPrzyciski);
        usunBtn.setFont(fontPrzyciski);

        JPanel panel = new JPanel(new BorderLayout());

        JPanel top = new JPanel();
        top.add(noweZadanieField);
        top.add(dodajBtn);

        JScrollPane scroll = new JScrollPane(tabela);

        JPanel bottom = new JPanel();
        bottom.add(usunBtn);

        panel.setBackground(new Color(245, 245, 250));

        tabela.setFillsViewportHeight(true);
        tabela.setGridColor(new Color(200, 200, 220));

        tabela.getTableHeader().setBackground(new Color(25, 50, 120));
        tabela.getTableHeader().setForeground(Color.WHITE);

        dodajBtn.setBackground(new Color(33, 150, 243));
        dodajBtn.setForeground(Color.WHITE);
        usunBtn.setBackground(new Color(244, 67, 54));
        usunBtn.setForeground(Color.WHITE);

        noweZadanieField.setBackground(Color.WHITE);
        noweZadanieField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        panel.add(top, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(bottom, BorderLayout.SOUTH);

        this.add(panel);
    }


    public void setLista(java.util.List<Zadanie> zadania) {
        tableModel.setRowCount(0);

        for (Zadanie z : zadania) {
            tableModel.addRow(new Object[]{
                z.getId(),
                z.getTresc(),
                z.isWykonane()
            });
        }
    }

    public String getNoweZadanieText() {
        return noweZadanieField.getText();
    }

    public Integer getSelectedId() {
        int row = tabela.getSelectedRow();
        if (row == -1) return null;
        return (Integer) tabela.getValueAt(row, 0);
    }

    public Boolean getSelectedWykonane(int row) {
        return (Boolean) tabela.getValueAt(row, 2);
    }

    public void addDodajListener(ActionListener l) { dodajBtn.addActionListener(l); }
    public void addUsunListener(ActionListener l) { usunBtn.addActionListener(l); }

    public void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Błąd", JOptionPane.ERROR_MESSAGE);
    }
}
