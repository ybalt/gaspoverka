package gaspoverka;

import javax.swing.*;
import java.awt.*;


public class CounterAddView extends JFrame {

    private Counter counter;

    public CounterAddView() {
        initComponents();

    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        KPV1 = new javax.swing.JTextField();
        KPV2 = new javax.swing.JTextField();
        KPV3 = new javax.swing.JTextField();
        KPV4 = new javax.swing.JTextField();
        KPV5 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        KPE1 = new javax.swing.JTextField();
        KPE2 = new javax.swing.JTextField();
        KPE3 = new javax.swing.JTextField();
        KPE4 = new javax.swing.JTextField();
        KPE5 = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        Type = new javax.swing.JTextField();
        Channel = new javax.swing.JTextField();
        UD = new javax.swing.JTextField();
        PL = new javax.swing.JTextField();
        IC = new javax.swing.JTextField();
        DIL = new javax.swing.JTextField();
        DIH = new javax.swing.JTextField();
        Error = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        Ok = new javax.swing.JButton();
        Cancel = new javax.swing.JButton();

        setTitle("Добавить счетчик");
        setMinimumSize(new java.awt.Dimension(474, 240));
        setResizable(false);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        jLabel1.setText("КТ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 7);
        getContentPane().add(jLabel1, gridBagConstraints);

        jLabel2.setText("1");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(1, 0, 0, 0);
        getContentPane().add(jLabel2, gridBagConstraints);

        jLabel3.setText("2");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        getContentPane().add(jLabel3, gridBagConstraints);

        jLabel4.setText("3");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        getContentPane().add(jLabel4, gridBagConstraints);

        jLabel5.setText("4");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        getContentPane().add(jLabel5, gridBagConstraints);

        jLabel6.setText("5");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        getContentPane().add(jLabel6, gridBagConstraints);

        jLabel7.setText("Значение");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridwidth = 2;
        getContentPane().add(jLabel7, gridBagConstraints);

        KPV1.setColumns(3);
        KPV1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPV1.setText("1.3");
        KPV1.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        getContentPane().add(KPV1, gridBagConstraints);

        KPV2.setColumns(3);
        KPV2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPV2.setText("2.5");
        KPV2.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        getContentPane().add(KPV2, gridBagConstraints);

        KPV3.setColumns(3);
        KPV3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPV3.setText("5");
        KPV3.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        getContentPane().add(KPV3, gridBagConstraints);

        KPV4.setColumns(3);
        KPV4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPV4.setText("12.5");
        KPV4.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        getContentPane().add(KPV4, gridBagConstraints);

        KPV5.setColumns(3);
        KPV5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPV5.setText("25");
        KPV5.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        getContentPane().add(KPV5, gridBagConstraints);

        jLabel8.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        getContentPane().add(jLabel8, gridBagConstraints);

        jLabel9.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        getContentPane().add(jLabel9, gridBagConstraints);

        jLabel10.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        getContentPane().add(jLabel10, gridBagConstraints);

        jLabel11.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        getContentPane().add(jLabel11, gridBagConstraints);

        jLabel12.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        getContentPane().add(jLabel12, gridBagConstraints);

        KPE1.setColumns(3);
        KPE1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPE1.setText("2");
        KPE1.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 1;
        getContentPane().add(KPE1, gridBagConstraints);

        KPE2.setColumns(3);
        KPE2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPE2.setText("1");
        KPE2.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 2;
        getContentPane().add(KPE2, gridBagConstraints);

        KPE3.setColumns(3);
        KPE3.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPE3.setText("1");
        KPE3.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 3;
        getContentPane().add(KPE3, gridBagConstraints);

        KPE4.setColumns(3);
        KPE4.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPE4.setText("1");
        KPE4.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 4;
        getContentPane().add(KPE4, gridBagConstraints);

        KPE5.setColumns(3);
        KPE5.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        KPE5.setText("1");
        KPE5.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 5;
        getContentPane().add(KPE5, gridBagConstraints);

        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel13.setText("Погрешность");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        getContentPane().add(jLabel13, gridBagConstraints);

        jLabel14.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        getContentPane().add(jLabel14, gridBagConstraints);

        jLabel15.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        getContentPane().add(jLabel15, gridBagConstraints);

        jLabel16.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        getContentPane().add(jLabel16, gridBagConstraints);

        jLabel17.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        getContentPane().add(jLabel17, gridBagConstraints);

        jLabel18.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        getContentPane().add(jLabel18, gridBagConstraints);

        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel19.setText("Тип СИ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.anchor = java.awt.GridBagConstraints.SOUTH;
        getContentPane().add(jLabel19, gridBagConstraints);

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel20.setText("Изм. канал");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 1;
        getContentPane().add(jLabel20, gridBagConstraints);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel21.setText("Усл. диам.");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 2;
        getContentPane().add(jLabel21, gridBagConstraints);

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel22.setText("Потеря давл.");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 3;
        getContentPane().add(jLabel22, gridBagConstraints);

        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel23.setText("Коэф. пер.");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 4;
        getContentPane().add(jLabel23, gridBagConstraints);

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setText("Диап. измер (верх-ниж)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 5;
        getContentPane().add(jLabel24, gridBagConstraints);

        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel25.setText("Погрешность");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 6;
        getContentPane().add(jLabel25, gridBagConstraints);

        Type.setColumns(5);
        Type.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Type.setText("RVG (G16)");
        Type.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        getContentPane().add(Type, gridBagConstraints);

        Channel.setColumns(5);
        Channel.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Channel.setText("2");
        Channel.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        getContentPane().add(Channel, gridBagConstraints);

        UD.setColumns(5);
        UD.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        UD.setText("50");
        UD.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        getContentPane().add(UD, gridBagConstraints);

        PL.setColumns(5);
        PL.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        PL.setText("20");
        PL.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        getContentPane().add(PL, gridBagConstraints);

        IC.setColumns(5);
        IC.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        IC.setText("14025");
        IC.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        getContentPane().add(IC, gridBagConstraints);

        DIL.setColumns(5);
        DIL.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        DIL.setText("25");
        DIL.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 5;
        getContentPane().add(DIL, gridBagConstraints);

        DIH.setColumns(5);
        DIH.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        DIH.setText("2.5");
        DIH.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 7;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        getContentPane().add(DIH, gridBagConstraints);

        Error.setColumns(5);
        Error.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        Error.setText("1");
        Error.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        getContentPane().add(Error, gridBagConstraints);

        jLabel28.setText("мм");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 8;
        gridBagConstraints.gridy = 2;
        getContentPane().add(jLabel28, gridBagConstraints);

        jLabel30.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 8;
        gridBagConstraints.gridy = 5;
        getContentPane().add(jLabel30, gridBagConstraints);

        jLabel31.setText("Па");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 8;
        gridBagConstraints.gridy = 3;
        getContentPane().add(jLabel31, gridBagConstraints);

        jLabel32.setText("имп/м3");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 8;
        gridBagConstraints.gridy = 4;
        getContentPane().add(jLabel32, gridBagConstraints);

        jLabel33.setText("%");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 8;
        gridBagConstraints.gridy = 6;
        getContentPane().add(jLabel33, gridBagConstraints);

        Ok.setText("Запись");
        Ok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OkActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.gridwidth = 3;
        getContentPane().add(Ok, gridBagConstraints);

        Cancel.setText("Отмена");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 0);
        getContentPane().add(Cancel, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    private void OkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OkActionPerformed
        try {
            int di = 1;
            int kp = 5;
        counter = new Counter(Type.getText(), kp, di);
        counter.setChannel(Integer.decode(Channel.getText()));
        counter.setUDiameter(Integer.decode(UD.getText()));
        counter.setPressureLeak(Integer.decode(PL.getText()));
        counter.setImpulseCount(Integer.decode(IC.getText()));
        
        for (int i=1; i<=di; i++) {
            counter.setMeasureRangeHigh(i, Float.valueOf(DIH.getText()));
            counter.setMeasureRangeLow(i, Float.valueOf(DIL.getText()));
        }

        counter.setError(Integer.decode(Error.getText()));

        for (int i=1; i<=kp; i++) {
            counter.setKPVal(i, Float.valueOf(KPE1.getText()));
        }

        counter.print();
         }
        catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_OkActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Cancel;
    private javax.swing.JTextField Channel;
    private javax.swing.JTextField DIH;
    private javax.swing.JTextField DIL;
    private javax.swing.JTextField Error;
    private javax.swing.JTextField IC;
    private javax.swing.JTextField KPE1;
    private javax.swing.JTextField KPE2;
    private javax.swing.JTextField KPE3;
    private javax.swing.JTextField KPE4;
    private javax.swing.JTextField KPE5;
    private javax.swing.JTextField KPV1;
    private javax.swing.JTextField KPV2;
    private javax.swing.JTextField KPV3;
    private javax.swing.JTextField KPV4;
    private javax.swing.JTextField KPV5;
    private javax.swing.JButton Ok;
    private javax.swing.JTextField PL;
    private javax.swing.JTextField Type;
    private javax.swing.JTextField UD;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables

}
