/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gaspoverka.table;

import gaspoverka.data.*;
import javax.swing.table.*;
import java.util.*;

/**
 *
 * @author Administrator
 */
public class MRTableModel extends AbstractTableModel {

    Counters counter;
    public static final int MRH_INDEX = 0;
    public static final int MRL_INDEX = 1;
    public static final int Error_INDEX = 2;
    protected String[] columnNames = {"ДИ.В", "ДИ.Н", "Погр"};
    protected Vector dataVector;
    boolean edit = false;

    public MRTableModel() {
        dataVector = new Vector();
        String[] st = {"", "", ""};
        dataVector.add(st);
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    public void set(Counters counter) {
        dataVector.clear();
        this.counter = counter;
        for (int i = 1; i <= counter.mr.getNum(); i++) {
            dataVector.add(counter.mr.getTable(i));
        }
        fireTableChanged(null); // notify everyone that we have a new table.
    }
    public void setRows(int i) {
        dataVector.clear();
        for (int j = 0; j<i; j++) {
            Vector v = new Vector();
            v.add(Float.valueOf("0"));
            v.add(Float.valueOf("0"));
            v.add(Integer.valueOf("0"));
            dataVector.add(v);
        }

    }
    @Override
    public Class getColumnClass(int column) {
        switch (column) {
            case MRH_INDEX:
            case MRL_INDEX:
                return Float.class;
            case Error_INDEX:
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
        if (!edit)
            return false;
        else
            return true;
    }

    public boolean isEdit() {
        return edit;
    }

    public void setEdit(boolean edit) {
        this.edit = edit;
    }

}


