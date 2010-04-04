package gaspoverka.panels;

import javax.swing.*;

import gaspoverka.data.*;
import gaspoverka.table.*;

public class ReferencePanel extends JPanel {

    MRTableModel addTableModel;
    Reference ref;

    public ReferencePanel(String type) {
        ref = new Reference();
        ref.load(type);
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
            ref.load(type);
            Type.setText(type);
            Channel.setText(String.valueOf(ref.getChannel()));
            UD.setText(String.valueOf(ref.getUDiameter()));
            PL.setText(String.valueOf(ref.getPressureLeak()));
            IC.setText(String.valueOf(ref.getImpulseCount()));
            addTableModel.reload(ref.getMR());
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
        MRSpinner.setValue(1);
        addTableModel.setMRRow(1);

    }

    private void MRSpinnerStateChanged(javax.swing.event.ChangeEvent evt) {
        addTableModel.setMRRow((Integer) MRSpinner.getValue());
    }

    private void initComponents() {

        java.awt.GridBagConstraints gridBagConstraints;

        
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
        
        jScrollPane1 = new javax.swing.JScrollPane();
        addTable = new javax.swing.JTable();
        MRSpinner = new javax.swing.JSpinner();

        setLayout(new java.awt.GridBagLayout());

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
    private javax.swing.JSpinner MRSpinner;
    private javax.swing.JTextField PL;
    private javax.swing.JTextField Type;
    private javax.swing.JTextField UD;
    private javax.swing.JTable addTable;
    
    private javax.swing.JLabel jLabel19;
  
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel28;
   
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
   
    private javax.swing.JScrollPane jScrollPane1;
}

