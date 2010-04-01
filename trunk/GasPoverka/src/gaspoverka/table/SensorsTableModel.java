package gaspoverka.table;


import java.util.*;
import gaspoverka.db.*;
import javax.swing.table.*;


public class SensorsTableModel extends AbstractTableModel {
private SensorsDB db;
    public static final int Type_INDEX = 0;
    public static final int Channel_INDEX = 1;
    public static final int MRH_INDEX = 2;
    public static final int MRL_INDEX = 3;
    public static final int Error_INDEX = 4;
    public static final int InfoOut_INDEX = 5;
    protected String[] columnNames = {"Тип", "Канал", "Д.и. верх", "Д.и. низ", "Погрешность", "Инф.вывод"};
    protected Vector dataVector;

    public SensorsTableModel() {
        this.db = new SensorsDB();
        set();
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    private void set() {
        this.dataVector = db.getTable();
        fireTableChanged(null); // notify everyone that we have a new table.
    }

    @Override
    public Class getColumnClass(int column) {
        switch (column) {
            case Type_INDEX:
                return String.class;
            case Channel_INDEX:
                return Integer.class;
            case MRH_INDEX:
            case MRL_INDEX:
                return Float.class;
            case Error_INDEX:
                return Integer.class;
            case InfoOut_INDEX:
                return String.class;
            default:
                return Object.class;
        }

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
