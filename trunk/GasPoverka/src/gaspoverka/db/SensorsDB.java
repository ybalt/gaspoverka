package gaspoverka.db;

import gaspoverka.data.*;
import org.hsqldb.jdbc.jdbcDataSource;
import java.sql.*;
import java.util.*;

public class SensorsDB {

    private Sensors sens;
    private Connection conn;

    public SensorsDB(Sensors sens) {
        this.sens = sens;
    }

    public SensorsDB() {
    }

    private void connect() {
        String db_name = ".//db//arch";
        try {
            jdbcDataSource dataSource = new jdbcDataSource();
            dataSource.setDatabase("jdbc:hsqldb:" + db_name);
            conn = dataSource.getConnection("sa", "");
        } catch (SQLException ex2) {
            ex2.printStackTrace();
        }
    }

    private void fin() {
        try {
            Statement st = conn.createStatement();
            st.execute("SHUTDOWN");
            conn.commit();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void save() {
        connect();
        int result;
        try {
            PreparedStatement saveSens = conn.prepareStatement("INSERT INTO SENSORS"
                    + "(TYPE, CHANNEL, MEASURERANGELOW, MEASURERANGEHIGH, ERROR, INFOOUT)"
                    + "VALUES (?,?,?,?,?,?)");


            saveSens.setString(1, sens.getType());
            saveSens.setInt(2, sens.getChannel());
            saveSens.setFloat(3, sens.getMRL());
            saveSens.setFloat(4, sens.getMRH());
            saveSens.setInt(5, sens.getError());
            saveSens.setString(6, sens.getInfoOut());
            result = saveSens.executeUpdate();
            if (result == 0) {
                conn.rollback();
            }
            saveSens.close();
            fin();

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public void load(String type) {
        connect();
        ResultSet resultCounter;
        ResultSet resultMR;

        try {
            PreparedStatement loadRef = conn.prepareStatement("SELECT "
                    + "TYPE, CHANNEL, MEASURERANGELOW, MEASURERANGEHIGH, ERROR, INFOOUT "
                    + "FROM SENSORS WHERE TYPE = ?",
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            loadRef.setString(1, type);

            resultCounter = loadRef.executeQuery();
            resultCounter.beforeFirst();
            if (!resultCounter.next()) {
                System.out.println("sensor not found");
                return;
            }
            sens.setType(resultCounter.getString(1));
            sens.setChannel(resultCounter.getInt(2));
            sens.setMRL(resultCounter.getFloat(3));
            sens.setMRH(resultCounter.getFloat(4));
            sens.setError(resultCounter.getInt(5));
            sens.setInfoOut(resultCounter.getString(6));

            fin();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public Vector getTable() {
        connect();
        Statement stat;
        ResultSet res = null;
        Vector vector = new Vector();
        try {
            stat = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            String query = "SELECT "
                    + "TYPE, CHANNEL, MEASURERANGELOW, MEASURERANGEHIGH, ERROR, INFOOUT "
                    + "FROM SENSORS";
            res = stat.executeQuery(query);
            fin();
            res.beforeFirst();
            while (res.next()) {
                Vector row = new Vector();
                row.add(res.getString(1));
                row.add(res.getInt(2));
                row.add(res.getFloat(3));
                row.add(res.getFloat(4));
                row.add(res.getInt(5));
                row.add(res.getString(6));
                vector.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return vector;

    }

    public Vector getList() {
        connect();
        Statement stat;
        ResultSet res = null;
        Vector vector = new Vector();
        try {
            stat = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            String query = "SELECT "
                    + "TYPE "
                    + "FROM SENSORS";
            res = stat.executeQuery(query);
            fin();
            res.beforeFirst();
            while (res.next()) {
                Vector row = new Vector();
                row.add(res.getString(1));
                vector.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return vector;
    }
}
