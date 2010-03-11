/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package gaspoverka;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

import org.hsqldb.jdbc.jdbcDataSource;

/**
 *
 * @author Administrator
 */
public class Db {

    Connection conn;

    public Db(String db_file_name_prefix) throws Exception {
        jdbcDataSource dataSource = new jdbcDataSource();
        dataSource.setDatabase("jdbc:hsqldb:" + db_file_name_prefix);
        conn = dataSource.getConnection("sa", "");
    }

    public void shutdown() throws SQLException {
       
            Statement st = conn.createStatement();
            st.execute("SHUTDOWN");
            conn.close();
       
    }

    public synchronized void query(String expression)  throws SQLException {
        try {
            Statement st = null;
            ResultSet rs = null;
            st = conn.createStatement();
            rs = st.executeQuery(expression);
            dump(rs);
            st.close();
        } catch (SQLException ex3) {
            ex3.printStackTrace();
        }

    }

    public synchronized void update(String expression) throws SQLException {
       
            Statement st = null;
            st = conn.createStatement();
            int i = st.executeUpdate(expression);
            if (i == -1) {
                System.out.println("db error : " + expression);
            }
            st.close();
       
    }

    public static void dump(ResultSet rs) throws SQLException {
       
            ResultSetMetaData meta = rs.getMetaData();
            int colmax = meta.getColumnCount();
            int i;
            Object o = null;
            for (; rs.next();) {
                for (i = 0; i < colmax; ++i) {
                    o = rs.getObject(i + 1);
                    System.out.print(o.toString() + " ");
                }
                System.out.println(" ");
            }
       
    }
}

