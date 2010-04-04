package gaspoverka;

import javax.swing.*;
import java.awt.*;

import gaspoverka.table.*;
import gaspoverka.panels.*;
import gaspoverka.data.*;

public class EditCounters extends JFrame {

    public final Counters counter;
    CounterTableModel cTableModel;
    CounterPanel cPanel;

    public EditCounters() {
        this.counter = new Counters();
        this.initComponents();
        this.setPanelData(this.counter.getFirst());
        cPanel.Enabled(false);
        cTable.setRowSelectionInterval(0, 0);
    }

    private void initComponents() {
        this.setTitle("Счетчики");
        this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        counterPanel = new JPanel();
        tablePanel = new JPanel();
        jsPanel = new JScrollPane();
        cTable = new JTable();
        addButton = new JButton();
        okButton = new JButton();
        cancelButton = new JButton();

        cTableModel = new CounterTableModel();
        cPanel = new CounterPanel(counter.getFirst());

        Container container = this.getContentPane();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));

        cTable.setModel(cTableModel);
        cTable.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cTableMouseClicked(evt);
            }
        });
        jsPanel.setViewportView(cTable);

        addButton.setText("Добавить новый счетчик");
        addButton.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });

        okButton.setText("Записать");
        okButton.setEnabled(false);
        okButton.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                okButtonActionPerformed(evt);
            }
        });

        cancelButton.setText("Отменить");
        cancelButton.setEnabled(false);
        cancelButton.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelButtonActionPerformed(evt);
            }
        });

        container.add(counterPanel);
        container.add(okButton);
        container.add(cancelButton);
        container.add(tablePanel);
        container.add(addButton);
        tablePanel.add(jsPanel);
        counterPanel.add(cPanel);

        pack();
    }

    private void cTableMouseClicked(java.awt.event.MouseEvent evt) {
        try {
            String type = (String) cTableModel.getValueAt(cTable.getSelectedRow(), 0);
            setPanelData(type);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {
        cPanel.Enabled(true);
        okButton.setEnabled(true);
        cancelButton.setEnabled(true);
        cPanel.setClear();
    }

    private void okButtonActionPerformed(java.awt.event.ActionEvent evt) {
        cPanel.updateCounter(counter.getType());
        this.setPanelData(this.counter.getFirst());
        cPanel.Enabled(false);
        cTable.setRowSelectionInterval(0, 0);

    }

    private void cancelButtonActionPerformed(java.awt.event.ActionEvent evt) {
        cPanel.Enabled(true);
        okButton.setEnabled(true);
        cancelButton.setEnabled(true);
        this.setPanelData(this.counter.getFirst());
    }

    private void setPanelData(String type) {
        try {
            System.out.println(type);
            cPanel.update(type);
            cPanel.Enabled(false);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    JPanel counterPanel;
    JPanel tablePanel;
    JScrollPane jsPanel;
    JTable cTable;
    JButton addButton;
    JButton okButton;
    JButton cancelButton;
}
