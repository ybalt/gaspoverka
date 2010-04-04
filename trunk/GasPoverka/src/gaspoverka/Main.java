package gaspoverka;

import javax.swing.*;
import javax.swing.UIManager;
import java.awt.*;

import gaspoverka.data.*;

public class Main extends JFrame {

    private javax.swing.JMenu Arch;
    private javax.swing.JMenuItem ArchCounter;
    private javax.swing.JMenuItem ArchRefrence;
    private javax.swing.JMenuItem ArchSensors;
    private javax.swing.JMenuItem RefCal;
    private javax.swing.JMenuItem RefIzm;
    private javax.swing.JMenuItem RefPov;
    private javax.swing.JMenu Reference;
    private javax.swing.JMenuBar menuBar;
    private JButton izmButton;
    private JButton povButton;
    private PoverkaIzm Izm;
    private PoverkaPov Pov;
    

    public Main() {
        initComponents();
        try {
            UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initComponents() {

        menuBar = new javax.swing.JMenuBar();
        Reference = new javax.swing.JMenu();
        RefIzm = new javax.swing.JMenuItem();
        RefPov = new javax.swing.JMenuItem();
        RefCal = new javax.swing.JMenuItem();
        Arch = new javax.swing.JMenu();
        ArchCounter = new javax.swing.JMenuItem();
        ArchRefrence = new javax.swing.JMenuItem();
        ArchSensors = new javax.swing.JMenuItem();
        
        izmButton = new JButton();
        povButton = new JButton();

        this.setTitle("ГАЗ-Поверка - ЗАО Белавтоматикасервис");
        this.setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Reference.setText("Аттестация");
        RefIzm.setText("Измерение");
        Reference.add(RefIzm);

        RefPov.setText("Поверка");
        Reference.add(RefPov);

        RefCal.setText("Калибровка");
        Reference.add(RefCal);

        menuBar.add(Reference);

        Arch.setText("Архив");

        ArchCounter.setText("Счетчики");
        ArchCounter.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ArchCounterActionPerformed(evt);
            }
        });
        Arch.add(ArchCounter);

        ArchRefrence.setText("Эталоны");
        ArchRefrence.addActionListener(new java.awt.event.ActionListener() {

            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ArchRefrenceActionPerformed(evt);
            }
        });

        Arch.add(ArchRefrence);

        ArchSensors.setText("Датчики");
        Arch.add(ArchSensors);

        menuBar.add(Arch);

        setJMenuBar(menuBar);
        Container container = this.getContentPane();
        
        GroupLayout layout = new GroupLayout(container);
        container.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(187, 187, 187)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(izmButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
                    .addComponent(povButton, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(202, 202, 202))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(136, 136, 136)
                .addComponent(izmButton, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(povButton, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(157, Short.MAX_VALUE))
        );
        izmButton.setText("Измерение");
        povButton.setText("Поверка");

        izmButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                izmButtonActionPerformed(evt);
            }
        });
        povButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                povButtonActionPerformed(evt);
            }
        });
        pack();
    }

    private void povButtonActionPerformed(java.awt.event.ActionEvent evt) {
        //Sensors sens = new Sensors();
        //sens.createStub();
       
        Pov = new PoverkaPov();
        Pov.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        Pov.setVisible(true);
    }
    private void izmButtonActionPerformed(java.awt.event.ActionEvent evt) {
        Izm = new PoverkaIzm();
        Izm.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        Izm.setVisible(true);
    }

    private void ArchCounterActionPerformed(java.awt.event.ActionEvent evt) {
        EditCounters editC = new EditCounters();
        editC.setVisible(true);
        editC.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
    }
    private void ArchRefrenceActionPerformed(java.awt.event.ActionEvent evt) {
        EditReference editR = new EditReference();
        editR.setVisible(true);
        editR.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {

            public void run() {
                Main mainFrame = new Main();
                mainFrame.setVisible(true);
            }
        });
    }
}
