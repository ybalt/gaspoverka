package gaspoverka.table;

import java.util.*;
import javax.swing.table.*;

public class IzmRefTableModel extends AbstractTableModel {

    public static final int G_INDEX = 0;
    public static final int P_INDEX = 1;
    public static final int T_INDEX = 2;
    public static final int V_INDEX = 3;
    public static final int Vpr_INDEX = 4;
    protected String[] columnNames = {"G", "P", "T", "V", "Vпр"};
    protected Vector dataVector;

    public IzmRefTableModel() {
        dataVector = new Vector();
        Vector row = new Vector();
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        dataVector.add(row);
        set();
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    public void set() {
        fireTableChanged(null);
    }

    public void addRow() {
        Vector row = new Vector();
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        dataVector.add(row);
        set();
    }

    public void delRow() {
        dataVector.remove(dataVector.size() - 1);
        set();
    }

    @Override
    public void setValueAt(Object value, int row, int col) {
        ((Vector) dataVector.get(row)).set(col, value);
        fireTableChanged(null);
    }

    @Override
    public Class getColumnClass(int column) {
        return Float.class;
    }

    public Object getValueAt(int row, int col) {
        return ((Vector) dataVector.get(row)).get(col);

    }

    public int getRowCount() {
        return dataVector.size();
    }

    public int getColumnCount() {
        return columnNames.length;
    }
    public void recalc() {
        float vpr;
        for (int i=0; i<dataVector.size();i++) {
            vpr = 0;
        }

    }
    @Override
    public boolean isCellEditable(int row, int col) {
        switch (col) {
            case G_INDEX:
            case P_INDEX:
            case T_INDEX:
                return true;
            default:
                return false;
        }
    }
}
