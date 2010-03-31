package gaspoverka.table;

import gaspoverka.data.*;
import gaspoverka.db.*;

import javax.swing.table.*;
import java.util.*;
import java.sql.*;

public class CounterTableModel extends AbstractTableModel {

    private CountersDB db;
    private ResultSet res;
    public static final int Type_INDEX = 0;
    public static final int Channel_INDEX = 1;
    public static final int UDiameter_INDEX = 2;
    public static final int PressureLeak_INDEX = 3;
    public static final int ImpulseCount_INDEX = 4;
    protected String[] columnNames = {"Тип", "Канал", "Усл.диаметр", "Потеря давл.", "Коэф. передачи"};
    protected Vector dataVector;

    public CounterTableModel() {
        this.db = new CountersDB();
        this.res = db.getTable();
        this.dataVector = new Vector();
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
    private void set(){
       try {
        res.beforeFirst();
        while (res.next()) {
        String[] record = new String[getColumnCount()];
        for (int i = 0; i < getColumnCount(); i++) {
          record[i] = res.getString(i + 1);
        }
        dataVector.addElement(record);
      }
      fireTableChanged(null); // notify everyone that we have a new table.
    }catch (Exception e) {e.printStackTrace();}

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
                return Integer.class;
            default:
                return Object.class;

        }

    }

    public Object getValueAt(int row, int col) {
        return ((String[]) dataVector.elementAt(row))[col];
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
