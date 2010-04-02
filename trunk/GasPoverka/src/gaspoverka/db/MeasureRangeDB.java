package gaspoverka.db;

import gaspoverka.data.*;
import org.hsqldb.jdbc.jdbcDataSource;
import java.sql.*;

public class MeasureRangeDB  {
    private MeasureRange mr;
    private Connection conn;

    public MeasureRangeDB(MeasureRange mr) {
        this.mr = mr;
    }

    public MeasureRangeDB() {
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
            PreparedStatement saveMR = conn.prepareStatement("INSERT INTO MEASURERANGE"
                    + "(TYPE, NUMBER, MEASURERANGELOW, MEASURERANGEHIGH, ERROR) "
                    + "VALUES (?,?,?,?,?)");
            for (int i = 1; i <= mr.getNum(); i++) {
                saveMR.setString(1, mr.getType());
                saveMR.setInt(2, mr.getNumber(i));
                saveMR.setFloat(3, mr.getMRL(i));
                saveMR.setFloat(4, mr.getMRH(i));
                saveMR.setInt(5, mr.getError(i));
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
        ResultSet resultMR;

        try {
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
            mr.setNum(i);
            resultMR.beforeFirst();
            mr.setType(type);
            while (resultMR.next()) {
                mr.setMRH(resultMR.getInt(2), resultMR.getFloat(3));
                mr.setMRL(resultMR.getInt(2), resultMR.getFloat(4));
                mr.setError(resultMR.getInt(2), resultMR.getInt(5));
            }
            fin();
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
