package gaspoverka.table;

import javax.swing.table.*;
import java.sql.*;
import org.hsqldb.jdbc.jdbcDataSource;

public class CounterTableModel extends AbstractTableModel {

    Connection conn;
    Statement stat;
    ResultSet resultSet;
    ResultSetMetaData metaData;

    int numberOfRows;

    public CounterTableModel(String db_name, String query) {
        try {
            jdbcDataSource dataSource = new jdbcDataSource();
            dataSource.setDatabase("jdbc:hsqldb:" + db_name);
            conn = dataSource.getConnection("sa", "");
            stat = conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
        } catch (SQLException ex2) {
            ex2.printStackTrace();
        }
        setQuery(query);

    }

    @Override
    public Class getColumnClass(int column) {
        try {
            String className = metaData.getColumnClassName(column + 1);
            System.out.println(className);
            return Class.forName(className);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Object.class;
    }

    public int getColumnCount() {
        try {
            return metaData.getColumnCount();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;


    }

    @Override
    public String getColumnName(int column) {
        try {
            return metaData.getColumnName(column + 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public int getRowCount() {
        return numberOfRows;
    }

    public Object getValueAt(int row, int column) {
        try {
            resultSet.absolute(row + 1);
            return resultSet.getObject(column + 1);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    @Override
    protected void finalize() {
        try {
            stat.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void setQuery(String query) {
        try {
            resultSet = stat.executeQuery(query);
            metaData = resultSet.getMetaData();

            resultSet.last();
            numberOfRows = resultSet.getRow();
            fireTableStructureChanged();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
