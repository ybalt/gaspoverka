package gaspoverka.tezd;

import gaspoverka.data.*;
import gaspoverka.table.*;

public class PoverkaIzm extends javax.swing.JFrame {

    Counters counter;
    Reference refrence;
    MRTableModel MRTM;
    KPTableModel KPTM;
    IzmRefTableModel RITM;
    IzmCountTableModel CITM;

    public PoverkaIzm() {
        counter = new Counters();
        refrence = new Reference();
        MRTM = new MRTableModel();
        KPTM = new KPTableModel();
        RITM = new IzmRefTableModel();
        CITM = new IzmCountTableModel();

        initComponents();
        setDefaultCloseOperation(javax.swing.WindowConstants.HIDE_ON_CLOSE);
        setTitle("Измерение");
        refreshData();
        tableRef.setSelectionMode(NORMAL);
        tableCounter.setSelectionMode(NORMAL);
       
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        delIzmButton = new javax.swing.JButton();
        newIzmButton = new javax.swing.JButton();
        flushIzmButton = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jspDev = new javax.swing.JScrollPane();
        tableCounter = new javax.swing.JTable();
        jspRef = new javax.swing.JScrollPane();
        tableRef = new javax.swing.JTable();
        devInfo = new javax.swing.JLayeredPane();
        PLL = new javax.swing.JLabel();
        PL = new javax.swing.JTextField();
        ICL = new javax.swing.JLabel();
        UDL = new javax.swing.JLabel();
        IC = new javax.swing.JTextField();
        UD = new javax.swing.JTextField();
        jspdevInfoKP = new javax.swing.JScrollPane();
        devInfoKP = new javax.swing.JTable();
        jspDevInfoMR = new javax.swing.JScrollPane();
        devInfoMR = new javax.swing.JTable();
        devSelection = new javax.swing.JPanel();
        refPane = new javax.swing.JLayeredPane();
        refCB = new javax.swing.JComboBox();
        refP = new javax.swing.JTextField();
        refT = new javax.swing.JTextField();
        refTL = new javax.swing.JLabel();
        refPL = new javax.swing.JLabel();
        devPane = new javax.swing.JLayeredPane();
        devCB = new javax.swing.JComboBox();
        devP = new javax.swing.JTextField();
        devT = new javax.swing.JTextField();
        devTL = new javax.swing.JLabel();
        devPL = new javax.swing.JLabel();
        RRL = new javax.swing.JLabel();
        CVL = new javax.swing.JLabel();
        RR = new javax.swing.JTextField();
        CV = new javax.swing.JTextField();
        startButton = new javax.swing.JToggleButton();
        stopButton = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        delIzmButton.setText("Удалить");
        delIzmButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delIzmButtonActionPerformed(evt);
            }
        });

        newIzmButton.setText("Новое");
        newIzmButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newIzmButtonActionPerformed(evt);
            }
        });

        flushIzmButton.setText("Очистить");

        jspDev.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Счетчик"));

        tableCounter.setBackground(new java.awt.Color(153, 255, 153));
        tableCounter.setModel(CITM);
        tableCounter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableCounterMouseClicked(evt);
            }
        });
        jspDev.setViewportView(tableCounter);

        jspRef.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Эталон"));

        tableRef.setBackground(new java.awt.Color(255, 102, 102));
        tableRef.setModel(RITM);
        tableRef.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableRefMouseClicked(evt);
            }
        });
        jspRef.setViewportView(tableRef);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jspRef, javax.swing.GroupLayout.PREFERRED_SIZE, 284, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jspDev, javax.swing.GroupLayout.DEFAULT_SIZE, 290, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jspRef, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jspDev, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        devInfo.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Информация")));

        PLL.setText("Потеря давления");
        PLL.setBounds(10, 40, 89, 14);
        devInfo.add(PLL, javax.swing.JLayeredPane.DEFAULT_LAYER);
        PL.setBounds(110, 40, 60, 20);
        devInfo.add(PL, javax.swing.JLayeredPane.DEFAULT_LAYER);

        ICL.setText("Коэф. передачи");
        ICL.setBounds(10, 60, 82, 14);
        devInfo.add(ICL, javax.swing.JLayeredPane.DEFAULT_LAYER);

        UDL.setText("Условный диаметр");
        UDL.setBounds(10, 20, 96, 14);
        devInfo.add(UDL, javax.swing.JLayeredPane.DEFAULT_LAYER);
        IC.setBounds(110, 60, 60, 20);
        devInfo.add(IC, javax.swing.JLayeredPane.DEFAULT_LAYER);
        UD.setBounds(110, 20, 60, 20);
        devInfo.add(UD, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jspdevInfoKP.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Контр. точки"));

        devInfoKP.setModel(KPTM);
        devInfoKP.getTableHeader().setResizingAllowed(false);
        devInfoKP.getTableHeader().setReorderingAllowed(false);
        jspdevInfoKP.setViewportView(devInfoKP);

        jspdevInfoKP.setBounds(130, 110, 170, 140);
        devInfo.add(jspdevInfoKP, javax.swing.JLayeredPane.DEFAULT_LAYER);

        jspDevInfoMR.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Диапазоны"));

        devInfoMR.setModel(MRTM);
        jspDevInfoMR.setViewportView(devInfoMR);

        jspDevInfoMR.setBounds(0, 110, 130, 140);
        devInfo.add(jspDevInfoMR, javax.swing.JLayeredPane.DEFAULT_LAYER);

        devSelection.setName(""); // NOI18N

        refPane.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Эталон")));
        refPane.setName(""); // NOI18N

        refCB.setModel(new javax.swing.DefaultComboBoxModel(refrence.getList()));
        refCB.setBounds(10, 20, 100, 20);
        refPane.add(refCB, javax.swing.JLayeredPane.DEFAULT_LAYER);
        refP.setBounds(60, 50, 50, 20);
        refPane.add(refP, javax.swing.JLayeredPane.DEFAULT_LAYER);
        refT.setBounds(60, 80, 50, 20);
        refPane.add(refT, javax.swing.JLayeredPane.DEFAULT_LAYER);

        refTL.setText("Т, С°");
        refTL.setBounds(10, 80, 25, 14);
        refPane.add(refTL, javax.swing.JLayeredPane.DEFAULT_LAYER);

        refPL.setText("P, кПа");
        refPL.setBounds(10, 50, 32, 14);
        refPane.add(refPL, javax.swing.JLayeredPane.DEFAULT_LAYER);

        devPane.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Счетчик")));
        devPane.setName(""); // NOI18N

        devCB.setModel(new javax.swing.DefaultComboBoxModel(counter.getList()));
        devCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                devCBActionPerformed(evt);
            }
        });
        devCB.setBounds(10, 20, 100, 20);
        devPane.add(devCB, javax.swing.JLayeredPane.DEFAULT_LAYER);
        devP.setBounds(60, 50, 50, 20);
        devPane.add(devP, javax.swing.JLayeredPane.DEFAULT_LAYER);
        devT.setBounds(60, 80, 50, 20);
        devPane.add(devT, javax.swing.JLayeredPane.DEFAULT_LAYER);

        devTL.setText("Т, С°");
        devTL.setBounds(10, 80, 25, 14);
        devPane.add(devTL, javax.swing.JLayeredPane.DEFAULT_LAYER);

        devPL.setText("P, кПа");
        devPL.setBounds(10, 50, 32, 14);
        devPane.add(devPL, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout devSelectionLayout = new javax.swing.GroupLayout(devSelection);
        devSelection.setLayout(devSelectionLayout);
        devSelectionLayout.setHorizontalGroup(
            devSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(devSelectionLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(refPane, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(devPane, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        devSelectionLayout.setVerticalGroup(
            devSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(devSelectionLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(devSelectionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(devPane, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(refPane, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        RRL.setText("Пер. вывода");

        CVL.setText("Контр. объем");

        startButton.setText("Старт");

        stopButton.setText("Стоп");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(devSelection, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(newIzmButton)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(10, 10, 10)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(CVL)
                                            .addComponent(RRL))))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(delIzmButton)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(flushIzmButton))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(CV, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(RR, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(stopButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(startButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(devInfo, javax.swing.GroupLayout.DEFAULT_SIZE, 298, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(devSelection, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(RRL)
                            .addComponent(RR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(startButton))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CVL)
                            .addComponent(CV, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(stopButton))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 47, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(flushIzmButton)
                                .addComponent(delIzmButton))
                            .addComponent(newIzmButton)))
                    .addComponent(devInfo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void newIzmButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newIzmButtonActionPerformed
        RITM.addRow();
        CITM.addRow();
    }//GEN-LAST:event_newIzmButtonActionPerformed

    private void tableRefMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableRefMouseClicked
    }//GEN-LAST:event_tableRefMouseClicked

    private void tableCounterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableCounterMouseClicked
    }//GEN-LAST:event_tableCounterMouseClicked

    private void delIzmButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delIzmButtonActionPerformed
        RITM.delRow();
        CITM.delRow();
    }//GEN-LAST:event_delIzmButtonActionPerformed

    private void devCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_devCBActionPerformed
       refreshData();
    }//GEN-LAST:event_devCBActionPerformed

    private void refreshData() {
        counter.load((String)devCB.getSelectedItem());
        UD.setText(String.valueOf(counter.getUD()));
        PL.setText(String.valueOf(counter.getPL()));
        IC.setText(String.valueOf(counter.getIC()));
        MRTM.reload(counter.getMR());
        KPTM.reload(counter.getKP());
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PoverkaIzm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField CV;
    private javax.swing.JLabel CVL;
    private javax.swing.JTextField IC;
    private javax.swing.JLabel ICL;
    private javax.swing.JTextField PL;
    private javax.swing.JLabel PLL;
    private javax.swing.JTextField RR;
    private javax.swing.JLabel RRL;
    private javax.swing.JTextField UD;
    private javax.swing.JLabel UDL;
    private javax.swing.JButton delIzmButton;
    private javax.swing.JComboBox devCB;
    private javax.swing.JLayeredPane devInfo;
    private javax.swing.JTable devInfoKP;
    private javax.swing.JTable devInfoMR;
    private javax.swing.JTextField devP;
    private javax.swing.JLabel devPL;
    private javax.swing.JLayeredPane devPane;
    private javax.swing.JPanel devSelection;
    private javax.swing.JTextField devT;
    private javax.swing.JLabel devTL;
    private javax.swing.JButton flushIzmButton;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jspDev;
    private javax.swing.JScrollPane jspDevInfoMR;
    private javax.swing.JScrollPane jspRef;
    private javax.swing.JScrollPane jspdevInfoKP;
    private javax.swing.JButton newIzmButton;
    private javax.swing.JComboBox refCB;
    private javax.swing.JTextField refP;
    private javax.swing.JLabel refPL;
    private javax.swing.JLayeredPane refPane;
    private javax.swing.JTextField refT;
    private javax.swing.JLabel refTL;
    private javax.swing.JToggleButton startButton;
    private javax.swing.JToggleButton stopButton;
    private javax.swing.JTable tableCounter;
    private javax.swing.JTable tableRef;
    // End of variables declaration//GEN-END:variables

}
