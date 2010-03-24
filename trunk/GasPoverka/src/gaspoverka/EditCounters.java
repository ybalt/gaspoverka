package gaspoverka;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


import java.sql.*;

import org.hsqldb.jdbc.jdbcDataSource;

public class EditCounters extends JFrame {

    Connection conn;

    public EditCounters() {
        try {
            openDB(".//db//arch");
            
        } catch (Exception ex2) {
        }
        Counter counter = new Counter();

        Container container = getContentPane();
        container.setLayout(new FlowLayout());
        container.add(new CounterAddPanel(counter));
        
        pack();
       
        setVisible(true);

    }

    private String getList() throws Exception
    {
        Statement statement = null;
        ResultSet resultSet = null;
        StringBuffer result = null;
        try {
            statement = conn.createStatement();
            resultSet = statement.executeQuery("SELECT * FROM COUNTERS");
            result = new StringBuffer();
            ResultSetMetaData metaData = resultSet.getMetaData();
            int numberOfColumns = metaData.getColumnCount();
            for (int i = 1; i <= numberOfColumns; i++) {
                result.append(metaData.getColumnName(i) + "\t");
            }
            result.append("\n");
            while (resultSet.next()) {
                for (int i = 1; i <= numberOfColumns; i++) {
                    result.append(resultSet.getObject(i) + "\t");
                }
            }
            result.append("\n");
            statement.close();


        } catch (SQLException ex2) {

            ex2.printStackTrace();
        }
        return result.toString();

    }
    private void createTable() throws Exception {
        Statement statement = null;

        try {
            statement = conn.createStatement();
            statement.execute("CREATE TABLE COUNTERS "
                    + "(Type CHAR(30), Channel INTEGER, UDiameter INTEGER, "
                    + "PressureLeak INTEGER, ImpulseCount INTEGER, MeasureRangeLow INTEGER, "
                    + "MeasureRangeHigh INTEGER, Error INTEGER, KP INTEGER, KPValue INTEGER, KPError INTEGER)");

            statement.close();


        } catch (SQLException ex2) {

            ex2.printStackTrace();
        }


    }

    private void openDB(String db_name) throws Exception {
        try {
            jdbcDataSource dataSource = new jdbcDataSource();
            dataSource.setDatabase("jdbc:hsqldb:" + db_name);
            conn = dataSource.getConnection("sa", "");
        } catch (SQLException ex2) {
            ex2.printStackTrace();
        }

    }
}
