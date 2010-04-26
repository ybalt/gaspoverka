package gaspoverka.table;

import java.util.*;
import javax.swing.table.*;

public class AttDevTM extends AbstractTableModel {
    public static final int N_INDEX = 0;
    public static final int V_INDEX = 1;
    public static final int VR_INDEX = 2;
    public static final int G_INDEX = 3;
    public static final int P_INDEX = 4;
    public static final int Dsys_INDEX = 5;
    public static final int S_INDEX = 6;
    public static final int Dsl_INDEX = 7;
    public static final int D_INDEX = 8;
    protected String[] columnNames = {"№", "V", "G", "P", "δсист", "S", "δслуч", "δ"};
    protected Vector dataVector;

    public AttDevTM() {
        dataVector = new Vector();
        Vector row = new Vector();
        row.add(Integer.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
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

    @Override
    public Class getColumnClass(int column) {
       switch (column) {
            case N_INDEX:
                return Integer.class;
            default:
                return Float.class; }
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

    @Override
    public boolean isCellEditable(int row, int col) {
        return false;
    }

}
