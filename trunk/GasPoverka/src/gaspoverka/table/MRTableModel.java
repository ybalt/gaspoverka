package gaspoverka.table;

import gaspoverka.data.*;
import javax.swing.table.*;
import java.util.*;

public class MRTableModel extends AbstractTableModel {

    MeasureRange mr;
    public static final int MRH_INDEX = 0;
    public static final int MRL_INDEX = 1;
    public static final int Error_INDEX = 2;
    protected String[] columnNames = {"ДИ.В", "ДИ.Н", "Погр"};
    protected Vector dataVector;
    boolean edit = false;

    public MRTableModel(String type) {
       set(type);
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    public void set(String type) {
        mr = new MeasureRange();
        dataVector = new Vector();
        mr.load(type);
        dataVector = mr.getTable();
        fireTableChanged(null); 
    }
    
    public void setAddMode() {
        dataVector.clear();
        Vector v = new Vector();
        v.add(Float.valueOf("0"));
        v.add(Float.valueOf("0"));
        v.add(Integer.valueOf("0"));
        dataVector.add(v);
        setEdit(true);
        fireTableChanged(null);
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
        switch (col) {
             case MRH_INDEX:
                return mr.getMRH(row+1);
             case MRL_INDEX:
                return mr.getMRL(row+1);
             case Error_INDEX:
                return mr.getError(row+1);
             default:
                return new Object();
         }

    }
    @Override
    public void setValueAt(Object value, int row, int col) {
        switch (col) {
             case MRH_INDEX:
                mr.setMRH(row+1, (Float)value);
             case MRL_INDEX:
                mr.setMRL(row+1, (Float)value);
             case Error_INDEX:
                mr.setError(row+1, (Integer)value);
         }
         fireTableChanged(null);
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


