package gaspoverka.panels;

import javax.swing.*;

import gaspoverka.data.*;
import gaspoverka.table.*;

public class CounterPanel extends JPanel {

    MRTableModel addTableModel;
    Counters counter;

    public CounterPanel(String type) {
        counter = new Counters();
        counter.load(type);
        addTableModel = new MRTableModel();
        initComponents();
        update(type);
    }

    public void updateCounter(String type) {
        
        //counter.tabl();
        //counter.createStub();
        //counter.save();
        /*
        counter.setType(Type.getText());
        counter.setChannel(Integer.valueOf(Channel.getText()));
        counter.setUDiameter(Integer.valueOf(UD.getText()));
        counter.setPressureLeak(Integer.valueOf(PL.getText()));
        counter.setImpulseCount(Integer.valueOf(IC.getText()));

        counter.getKP().setKP(1, Float.valueOf(KPV1.getText()), Integer.getInteger(KPE1.getText()));
        counter.getKP().setKP(2, Float.valueOf(KPV2.getText()), Integer.getInteger(KPE2.getText()));
        counter.getKP().setKP(3, Float.valueOf(KPV3.getText()), Integer.getInteger(KPE3.getText()));
        counter.getKP().setKP(4, Float.valueOf(KPV4.getText()), Integer.getInteger(KPE4.getText()));
        counter.getKP().setKP(5, Float.valueOf(KPV5.getText()), Integer.getInteger(KPE5.getText()));
        try {
            addTableModel.update(counter.getMR());
            counter.save();
        } catch (Exception e) {
            e.printStackTrace();
        }
            */

    }

    public void update(String type) {
        try {
            counter.load(type);
            Type.setText(type);
            Channel.setText(String.valueOf(counter.getChannel()));
            UD.setText(String.valueOf(counter.getUDiameter()));
            PL.setText(String.valueOf(counter.getPressureLeak()));
            IC.setText(String.valueOf(counter.getImpulseCount()));

            KPV1.setText(String.valueOf(counter.getKP().getValue(1)));
            KPV2.setText(String.valueOf(counter.getKP().getValue(2)));
            KPV3.setText(String.valueOf(counter.getKP().getValue(3)));
            KPV4.setText(String.valueOf(counter.getKP().getValue(4)));
            KPV5.setText(String.valueOf(counter.getKP().getValue(5)));

            KPE1.setText(String.valueOf(counter.getKP().getError(1)));
            KPE2.setText(String.valueOf(counter.getKP().getError(2)));
            KPE3.setText(String.valueOf(counter.getKP().getError(3)));
            KPE4.setText(String.valueOf(counter.getKP().getError(4)));
            KPE5.setText(String.valueOf(counter.getKP().getError(5)));
            addTableModel.reload(counter.getMR());
            MRSpinner.setValue(addTableModel.getRowCount());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void Enabled(Boolean value) {
        Type.setEnabled(value);
        Channel.setEnabled(value);
        UD.setEnabled(value);
        PL.setEnabled(value);
        IC.setEnabled(value);

        KPE1.setEnabled(value);
        KPE2.setEnabled(value);
        KPE3.setEnabled(value);
        KPE4.setEnabled(value);
        KPE5.setEnabled(value);

        KPV1.setEnabled(value);
        KPV2.setEnabled(value);
        KPV3.setEnabled(value);
        KPV4.setEnabled(value);
        KPV5.setEnabled(value);
        MRSpinner.setEnabled(value);
        addTable.setEnabled(value);
        addTableModel.setEdit(value);
    }

    public void setClear() {
        String text = new String("");
        Type.setText(text);
        Channel.setText(text);
        UD.setText(text);
        PL.setText(text);
        IC.setText(text);

        KPE1.setText(text);
        KPE2.setText(text);
        KPE3.setText(text);
        KPE4.setText(text);
        KPE5.setText(text);

        KPV1.setText(text);
        KPV2.setText(text);
        KPV3.setText(text);
        KPV4.setText(text);
        KPV5.setText(text);
        MRSpinner.setValue(1);
        addTableModel.setMRRow(1);

    }

    private void MRSpinnerStateChanged(javax.swing.event.ChangeEvent evt) {
        addTableModel.setMRRow((Integer) MRSpinner.getValue());
    }

    private void initComponents() {

        java.awt.GridBagConstraints gridBagConstraints;

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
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
        Type = new javax.swing.JTextField();
        Channel = new javax.swing.JTextField();
        UD = new javax.swing.JTextField();
        PL = new javax.swing.JTextField();
        IC = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        KPV1 = new javax.swing.JTextField();
        KPV2 = new javax.swing.JTextField();
        KPV3 = new javax.swing.JTextField();
        KPV4 = new javax.swing.JTextField();
        KPV5 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        addTable = new javax.swing.JTable();
        MRSpinner = new javax.swing.JSpinner();

        setLayout(new java.awt.GridBagLayout());

        jLabel1.setText("КТ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 7);
        add(jLabel1, gridBagConstraints);

        jLabel2.setText("1");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(1, 0, 0, 0);
        add(jLabel2, gridBagConstraints);

        jLabel3.setText("2");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        add(jLabel3, gridBagConstraints);

        jLabel4.setText("3");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        add(jLabel4, gridBagConstraints);

        jLabel5.setText("4");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        add(jLabel5, gridBagConstraints);

        jLabel6.setText("5");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        add(jLabel6, gridBagConstraints);

        jLabel7.setText("Значение");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridwidth = 2;
        add(jLabel7, gridBagConstraints);

        jLabel8.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        add(jLabel8, gridBagConstraints);

        jLabel9.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        add(jLabel9, gridBagConstraints);

        jLabel10.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        add(jLabel10, gridBagConstraints);

        jLabel11.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        add(jLabel11, gridBagConstraints);

        jLabel12.setText("м3/ч");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.insets = new java.awt.Insets(0, 1, 0, 17);
        add(jLabel12, gridBagConstraints);

        KPE1.setColumns(3);
        KPE1.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        KPE1.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 1;
        add(KPE1, gridBagConstraints);

        KPE2.setColumns(3);
        KPE2.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        KPE2.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 2;
        add(KPE2, gridBagConstraints);

        KPE3.setColumns(3);
        KPE3.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        KPE3.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 3;
        add(KPE3, gridBagConstraints);

        KPE4.setColumns(3);
        KPE4.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        KPE4.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 4;
        add(KPE4, gridBagConstraints);

        KPE5.setColumns(3);
        KPE5.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        KPE5.setMinimumSize(new java.awt.Dimension(30, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 5;
        add(KPE5, gridBagConstraints);

        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel13.setText("Погрешность");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        add(jLabel13, gridBagConstraints);

        jLabel14.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        add(jLabel14, gridBagConstraints);

        jLabel15.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        add(jLabel15, gridBagConstraints);

        jLabel16.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        add(jLabel16, gridBagConstraints);

        jLabel17.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        add(jLabel17, gridBagConstraints);

        jLabel18.setText("±");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.insets = new java.awt.Insets(0, 7, 0, 0);
        add(jLabel18, gridBagConstraints);

        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel19.setText("Тип СИ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.SOUTH;
        add(jLabel19, gridBagConstraints);

        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel20.setText("Изм. канал");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 2;
        add(jLabel20, gridBagConstraints);

        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel21.setText("Усл. диам.");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 3;
        add(jLabel21, gridBagConstraints);

        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel22.setText("Потеря давл.");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 4;
        add(jLabel22, gridBagConstraints);

        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel23.setText("Коэф. пер.");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 5;
        gridBagConstraints.gridy = 5;
        add(jLabel23, gridBagConstraints);

        Type.setColumns(5);
        Type.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        //Type.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        add(Type, gridBagConstraints);

        Channel.setColumns(5);
        Channel.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        Channel.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        add(Channel, gridBagConstraints);

        UD.setColumns(5);
        UD.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        UD.setText("");
        UD.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        add(UD, gridBagConstraints);

        PL.setColumns(5);
        PL.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        PL.setText("");
        PL.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        add(PL, gridBagConstraints);

        IC.setColumns(5);
        IC.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        IC.setMinimumSize(new java.awt.Dimension(46, 20));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 6;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.insets = new java.awt.Insets(1, 1, 1, 1);
        add(IC, gridBagConstraints);

        jLabel28.setText("мм");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 7;
        gridBagConstraints.gridy = 3;
        add(jLabel28, gridBagConstraints);

        jLabel31.setText("Па");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 7;
        gridBagConstraints.gridy = 4;
        add(jLabel31, gridBagConstraints);

        jLabel32.setText("имп/м3");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 7;
        gridBagConstraints.gridy = 5;
        add(jLabel32, gridBagConstraints);

        KPV1.setColumns(3);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        add(KPV1, gridBagConstraints);

        KPV2.setColumns(3);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        add(KPV2, gridBagConstraints);

        KPV3.setColumns(3);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        add(KPV3, gridBagConstraints);

        KPV4.setColumns(3);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        add(KPV4, gridBagConstraints);

        KPV5.setColumns(3);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        add(KPV5, gridBagConstraints);

        jScrollPane1.setPreferredSize(new java.awt.Dimension(150, 150));

        addTable.setModel(addTableModel);
        addTable.setColumnSelectionAllowed(false);
        addTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(addTable);
        addTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 8;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridheight = 7;
        add(jScrollPane1, gridBagConstraints);

        MRSpinner.setModel(new javax.swing.SpinnerNumberModel(Integer.valueOf(1), Integer.valueOf(1), null, Integer.valueOf(1)));
        MRSpinner.addChangeListener(new javax.swing.event.ChangeListener() {

            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                MRSpinnerStateChanged(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 8;
        gridBagConstraints.gridy = 0;
        add(MRSpinner, gridBagConstraints);
    }
    private javax.swing.JTextField Channel;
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
    private javax.swing.JSpinner MRSpinner;
    private javax.swing.JTextField PL;
    private javax.swing.JTextField Type;
    private javax.swing.JTextField UD;
    private javax.swing.JTable addTable;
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
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
}
