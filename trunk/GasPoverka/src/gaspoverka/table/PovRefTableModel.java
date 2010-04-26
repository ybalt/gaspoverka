package gaspoverka.table;
import java.util.*;
import javax.swing.table.*;

public class PovRefTableModel extends AbstractTableModel {
    public static final int N_INDEX = 0;
    public static final int G_INDEX = 1;
    public static final int P_INDEX = 2;
    public static final int T_INDEX = 3;
    public static final int V_INDEX = 4;
    public static final int Vpr_INDEX = 5;
    protected String[] columnNames = {"№","G", "P", "T", "V", "Vпр"};
    protected Vector dataVector;

    public PovRefTableModel() {
        dataVector = new Vector();
        for (int i=0; i<15;i++) {
        Vector row = new Vector();
        row.add(String.valueOf(i/3+1));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        row.add(Float.valueOf("0"));
        dataVector.add(row);}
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
        if (column==N_INDEX){ return String.class;}
        else {        return Float.class;}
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
        return true;
    }

}
