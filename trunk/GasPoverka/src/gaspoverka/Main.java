package gaspoverka;

import javax.swing.*;
import javax.swing.UIManager;
import java.awt.*;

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
    private javax.swing.JPanel Izm;
    private javax.swing.JPanel Pov;
    private javax.swing.JTabbedPane jtPane;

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
        jtPane = new javax.swing.JTabbedPane();
        Izm = new javax.swing.JPanel();
        Pov = new javax.swing.JPanel();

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
        Arch.add(ArchRefrence);

        ArchSensors.setText("Датчики");
        Arch.add(ArchSensors);

        menuBar.add(Arch);

        setJMenuBar(menuBar);
        Container container = this.getContentPane();
        GroupLayout layout = new GroupLayout(container);
        container.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 600, Short.MAX_VALUE));
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING).addGap(0, 400, Short.MAX_VALUE));
        this.setTitle("ГАЗ-Поверка - ЗАО Белавтоматикасервис");
        javax.swing.GroupLayout IzmLayout = new javax.swing.GroupLayout(Izm);
        Izm.setLayout(IzmLayout);
        IzmLayout.setHorizontalGroup(
                IzmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 395, Short.MAX_VALUE));
        IzmLayout.setVerticalGroup(
                IzmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 272, Short.MAX_VALUE));

        jtPane.addTab("Измерение", Izm);

        javax.swing.GroupLayout PovLayout = new javax.swing.GroupLayout(Pov);
        Pov.setLayout(PovLayout);
        PovLayout.setHorizontalGroup(
                PovLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 395, Short.MAX_VALUE));
        PovLayout.setVerticalGroup(
                PovLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 272, Short.MAX_VALUE));

        jtPane.addTab("Поверка", Pov);

        //javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 600, Short.MAX_VALUE).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jtPane, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)));
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 400, Short.MAX_VALUE).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jtPane, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)));




        pack();
    }

    private void ArchCounterActionPerformed(java.awt.event.ActionEvent evt) {
        EditCounters edit = new EditCounters();
        edit.setVisible(true);
        edit.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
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
