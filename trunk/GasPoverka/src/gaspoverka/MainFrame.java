package gaspoverka;

import javax.swing.*;
import javax.swing.UIManager;

public class MainFrame extends JFrame {

    public MainFrame() {
        initComponents();
        try {
        UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");
        SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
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

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 279, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ArchCounterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ArchCounterActionPerformed
        EditCounters edit = new EditCounters();
        edit.setVisible(true);
        edit.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
    }//GEN-LAST:event_ArchCounterActionPerformed

    public static void main() {
        java.awt.EventQueue.invokeLater(new Runnable() {

            public void run() {
                MainFrame mainFrame = new MainFrame();
                mainFrame.setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu Arch;
    private javax.swing.JMenuItem ArchCounter;
    private javax.swing.JMenuItem ArchRefrence;
    private javax.swing.JMenuItem ArchSensors;
    private javax.swing.JMenuItem RefCal;
    private javax.swing.JMenuItem RefIzm;
    private javax.swing.JMenuItem RefPov;
    private javax.swing.JMenu Reference;
    private javax.swing.JMenuBar menuBar;
    // End of variables declaration//GEN-END:variables
}
