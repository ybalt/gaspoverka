package gaspoverka.db;

import gaspoverka.data.*;
import org.hsqldb.jdbc.jdbcDataSource;
import java.sql.*;
import java.util.*;

public class ReferenceDB {

    private Reference ref;
    private Connection conn;

    public ReferenceDB(Reference ref) {
        this.ref = ref;
    }

    public ReferenceDB()
    {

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
            PreparedStatement saveRef = conn.prepareStatement("INSERT INTO REFERENCE"
                    + "(TYPE, CHANNEL, UDIAMETER, PRESSURELEAK, IMPULSECOUNT, MINIMPULSECOUNT)"
                    + "VALUES (?,?,?,?,?,?)");


            saveRef.setString(1, ref.getType());
            saveRef.setInt(2, ref.getChannel());
            saveRef.setInt(3, ref.getUDiameter());
            saveRef.setInt(4, ref.getPressureLeak());
            saveRef.setInt(5, ref.getImpulseCount());
            saveRef.setInt(6, ref.getMinImpulseCount());
            result = saveRef.executeUpdate();
            if (result == 0) {
                conn.rollback();
            }
            saveRef.close();

            PreparedStatement saveMR = conn.prepareStatement("INSERT INTO MEASURERANGE"
                    + "(TYPE, NUMBER, MEASURERANGELOW, MEASURERANGEHIGH, ERROR) "
                    + "VALUES (?,?,?,?,?)");
            for (int i = 1; i <= ref.mr.getNum(); i++) {
                saveMR.setString(1, ref.getType());
                saveMR.setInt(2, ref.mr.getNumber(i));
                saveMR.setFloat(3, ref.mr.getMRL(i));
                saveMR.setFloat(4, ref.mr.getMRH(i));
                saveMR.setInt(5, ref.mr.getError(i));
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
        ResultSet resultMR;

        try {
            PreparedStatement loadRef = conn.prepareStatement("SELECT "
                    + "TYPE, CHANNEL, UDIAMETER, PRESSURELEAK, IMPULSECOUNT, MINIMPULSECOUNT "
                    + "FROM REFERENCE WHERE TYPE = ?",
            ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);
            loadRef.setString(1, type);

            resultCounter = loadRef.executeQuery();
            resultCounter.beforeFirst();
            if (!resultCounter.next()) {
                System.out.println("reference not found");
                return;
            }
            ref.setType(resultCounter.getString(1));
            ref.setChannel(resultCounter.getInt(2));
            ref.setUDiameter(resultCounter.getInt(3));
            ref.setPressureLeak(resultCounter.getInt(4));
            ref.setImpulseCount(resultCounter.getInt(5));
            ref.setMinImpulseCount(resultCounter.getInt(6));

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
            ref.mr = new MeasureRange(resultMR.getRow());
            resultMR.beforeFirst();
            while (resultMR.next()) {
                ref.mr.setMR(resultMR.getInt(2), resultMR.getFloat(3), resultMR.getFloat(4), resultMR.getInt(4));
            }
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
                    + "TYPE, CHANNEL, UDIAMETER, PRESSURELEAK, IMPULSECOUNT, MINIMPULSECOUNT "
                    + "FROM REFENCE";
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
                row.add(res.getInt(6));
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
                    + "FROM REFENCE";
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
