package gaspoverka;

import javax.swing.*;
import gaspoverka.table.CounterTableModel;
import java.awt.*;

public class EditCounters extends JFrame {

     JPanel counterPanel;
     JPanel tablePanel;
     JScrollPane jsPanel;
     JTable cTable;
     JButton addButton;
     CounterTableModel cTableModel;

     public EditCounters()
     {
        initComponents();
     }
     private void initComponents() {
        this.setTitle("Счетчики");
        this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

        counterPanel = new javax.swing.JPanel();
        tablePanel = new javax.swing.JPanel();
        jsPanel = new javax.swing.JScrollPane();
        cTable = new javax.swing.JTable();
        addButton = new javax.swing.JButton();

        cTableModel = new CounterTableModel();

        cTable.setModel(cTableModel);
        cTable.addMouseListener(new java.awt.event.MouseAdapter() {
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

        Container container = this.getContentPane();
        container.setLayout(new FlowLayout());
        container.add(counterPanel);
        container.add(addButton);
        container.add(tablePanel);
        tablePanel.add(jsPanel);

        pack();
    }


     private void cTableMouseClicked(java.awt.event.MouseEvent evt) {
        try {
            String type = (String) cTableModel.getValueAt(cTable.getSelectedRow(), 0);
            setPanelData(type);
            System.out.println(type);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {
        //addPanel.setEnabled(true);

    }
    private void setPanelData(String type) {
       /* try {
            counter = new Counters();
            counter.load(type);
            addPanel.update(counter);
        } catch (Exception e) {
            e.printStackTrace();
        }*/

    }
}
