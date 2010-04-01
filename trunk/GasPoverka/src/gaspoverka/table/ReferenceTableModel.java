package gaspoverka.table;


import java.util.*;
import gaspoverka.db.*;
import javax.swing.table.*;



public class ReferenceTableModel extends AbstractTableModel {
    private ReferenceDB db;
    public static final int Type_INDEX = 0;
    public static final int Channel_INDEX = 1;
    public static final int UDiameter_INDEX = 2;
    public static final int PressureLeak_INDEX = 3;
    public static final int ImpulseCount_INDEX = 4;
    public static final int MinImpulseCount_INDEX = 5;
    protected String[] columnNames = {"Тип", "Канал", "Усл.диаметр", "Потеря давл.", "Коэф. передачи", "Мин. число имп."};
    protected Vector dataVector;

    public ReferenceTableModel() {
        this.db = new ReferenceDB();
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
            case UDiameter_INDEX:
            case PressureLeak_INDEX:
            case ImpulseCount_INDEX:
            case MinImpulseCount_INDEX:
                return Integer.class;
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
