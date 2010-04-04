package gaspoverka.db;

import gaspoverka.data.*;
import org.hsqldb.jdbc.jdbcDataSource;
import java.sql.*;
import java.util.*;

public class CountersDB {

    private Counters counter;
    private Connection conn;

    public CountersDB(Counters counter) {
        this.counter = counter;
    }

    public CountersDB() {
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
                    + "FROM COUNTERS";
            res = stat.executeQuery(query);
            fin();
            res.beforeFirst();
            int i = 0;
            while (res.next()) {
                vector.add(res.getString(1));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return vector;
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
                    + "TYPE, CHANNEL, UDIAMETER, PRESSURELEAK, IMPULSECOUNT "
                    + "FROM COUNTERS";
            res = stat.executeQuery(query);
            fin();
            res.beforeFirst();
            while (res.next()) {
                Vector row = new Vector();
                row.add(res.getString(1));
                row.add(res.getInt(2));
                row.add(res.getInt(3));
                row.add(res.getInt(4));
                row.add(res.getInt(5));
                vector.add(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return vector;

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
            PreparedStatement saveCounter = conn.prepareStatement("INSERT INTO COUNTERS"
                    + "(TYPE, CHANNEL, UDIAMETER, PRESSURELEAK, IMPULSECOUNT)"
                    + "VALUES (?,?,?,?,?)");


            saveCounter.setString(1, counter.getType());
            saveCounter.setInt(2, counter.getChannel());
            saveCounter.setInt(3, counter.getUDiameter());
            saveCounter.setInt(4, counter.getPressureLeak());
            saveCounter.setInt(5, counter.getImpulseCount());
            result = saveCounter.executeUpdate();
            if (result == 0) {
                conn.rollback();
            }
            saveCounter.close();
            PreparedStatement saveKP = conn.prepareStatement("INSERT INTO COUNTERSKP"
                    + "(TYPE, KP, VALUE, ERROR) "
                    + "VALUES (?,?,?,?)");
            for (int i = 1; i <= counter.getKP().getNum(); i++) {
                saveKP.setString(1, counter.getKP().getType());
                saveKP.setInt(2, counter.getKP().getKP(i));
                saveKP.setFloat(3, counter.getKP().getValue(i));
                saveKP.setInt(4, counter.getKP().getError(i));
                result = saveKP.executeUpdate();
                if (result == 0) {
                    conn.rollback();
                }

            }
            saveKP.close();
            PreparedStatement saveMR = conn.prepareStatement("INSERT INTO MEASURERANGE"
                    + "(TYPE, NUMBER, MEASURERANGELOW, MEASURERANGEHIGH, ERROR) "
                    + "VALUES (?,?,?,?,?)");
            for (int i = 1; i <= counter.getMR().getNum(); i++) {
                saveMR.setString(1, counter.getMR().getType());
                saveMR.setInt(2, counter.getMR().getNumber(i));
                saveMR.setFloat(3, counter.getMR().getMRL(i));
                saveMR.setFloat(4, counter.getMR().getMRH(i));
                saveMR.setFloat(5, counter.getMR().getError(i));
                result = saveMR.executeUpdate();
                if (result == 0) {
                    conn.rollback();
                }

            }
            saveMR.close();
            fin();


        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public void load(String type) {
        connect();
        ResultSet resultCounter;
        ResultSet resultKP;
        ResultSet resultMR;
        try {
            PreparedStatement loadCounter = conn.prepareStatement("SELECT "
                    + "TYPE, CHANNEL, UDIAMETER, PRESSURELEAK, IMPULSECOUNT "
                    + "FROM COUNTERS WHERE TYPE = ?",
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);

            loadCounter.setString(1, type);

            resultCounter = loadCounter.executeQuery();
            resultCounter.beforeFirst();
            if (!resultCounter.next()) {
                System.out.println("counter not found");
                return;
            }
            counter.setType(resultCounter.getString(1));
            counter.setChannel(resultCounter.getInt(2));
            counter.setUDiameter(resultCounter.getInt(3));
            counter.setPressureLeak(resultCounter.getInt(4));
            counter.setImpulseCount(resultCounter.getInt(5));

            PreparedStatement loadKP = conn.prepareStatement("SELECT "
                    + "TYPE, KP, VALUE, ERROR "
                    + "FROM COUNTERSKP WHERE TYPE = ?",
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            loadKP.setString(1, type);
            resultKP = loadKP.executeQuery();
            if (!resultKP.next()) {
                System.out.println("kp not found");
                return;
            }
            resultKP.last();
            //counter.kp = new CountersKP(resultKP.getRow());
            resultKP.beforeFirst();
            while (resultKP.next()) {
                counter.getKP().setKP(resultKP.getInt(2), resultKP.getFloat(3), resultKP.getInt(4));
            }

            PreparedStatement loadMR = conn.prepareStatement("SELECT "
                    + "TYPE, NUMBER, MEASURERANGELOW, MEASURERANGEHIGH, ERROR "
                    + "FROM MEASURERANGE WHERE TYPE = ?",
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            loadMR.setString(1, type);
            resultMR = loadMR.executeQuery();
            if (!resultMR.next()) {
                System.out.println("mr not found");
                return;
            }
            resultMR.last();
            resultMR.beforeFirst();
            int i = 0;
            while (resultMR.next()) {
                i++;
            }
            counter.getMR().setNum(i);
            resultMR.beforeFirst();
            counter.getMR().setType(type);
            while (resultMR.next()) {
                counter.getMR().setMRH(resultMR.getInt(2), resultMR.getFloat(3));
                counter.getMR().setMRL(resultMR.getInt(2), resultMR.getFloat(4));
                counter.getMR().setError(resultMR.getInt(2), resultMR.getFloat(5));
            }
            fin();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    private void execQuery(String string) {
        Statement stat;
        try {
            stat = conn.createStatement();
            stat.executeUpdate(string);
            conn.commit();
            stat.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteTables() {
        connect();
        String query;
        
        query = "DROP TABLE COUNTERS";
        execQuery(query);
        query = "DROP TABLE REFERENCE";
        execQuery(query);
        query = "DROP TABLE MEASURERANGE";
        execQuery(query);
        query = "DROP TABLE COUNTERSKP";
        execQuery(query);
        query = "DROP TABLE SENSORS";
        execQuery(query);
        query = "DROP TABLE EVALERROR";
        execQuery(query);
        fin();
    }

    public void createTables() {
        connect();
        String query;
        
        query = "CREATE CACHED TABLE COUNTERS"
                + "(TYPE CHAR(255),CHANNEL INTEGER,UDIAMETER INTEGER"
                + ",PRESSURELEAK INTEGER,IMPULSECOUNT INTEGER)";
        execQuery(query);
        query = "CREATE CACHED TABLE REFERENCE"
                + "(TYPE CHAR(255),CHANNEL INTEGER,UDIAMETER INTEGER"
                + ",PRESSURELEAK INTEGER,IMPULSECOUNT INTEGER,"
                + "MINIMPULSECOUNT INTEGER)";
        execQuery(query);
        query = "CREATE CACHED TABLE MEASURERANGE"
                + "(TYPE CHAR(255),NUMBER INTEGER,MEASURERANGELOW FLOAT,"
                + "MEASURERANGEHIGH FLOAT, ERROR FLOAT)";
        execQuery(query);
        query = "CREATE CACHED TABLE COUNTERSKP"
                + "(TYPE CHAR(255),KP INTEGER,VALUE FLOAT,"
                + "ERROR INTEGER)";
        execQuery(query);

        query = "CREATE CACHED TABLE SENSORS"
                + "(TYPE CHAR(255), CHANNEL INTEGER, MEASURERANGELOW FLOAT,"
                + "MEASURERANGEHIGH FLOAT, ERROR INTEGER, INFOOUT CHAR(30))";
        execQuery(query);

        query = "CREATE CACHED TABLE EVALERROR"
                + "(TYPE CHAR(255), POINT INTEGER, NUMBER INTEGER,"
                + "RESULT FLOAT, MEDVAL FLOAT, SYSERROR FLOAT,"
                + "MEDSQDEV FLOAT, RANDERROR FLOAT, RELATIVERROR FLOAT)";
        execQuery(query);
        fin();
    }
}
