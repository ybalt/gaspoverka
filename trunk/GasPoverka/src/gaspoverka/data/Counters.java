package gaspoverka.data;

import java.sql.*;
import org.hsqldb.jdbc.jdbcDataSource;

public class Counters {

    private String Type;
    private int Channel;
    private int UDiameter;
    private int PressureLeak;
    private int ImpulseCount;
    public CountersKP kp;
    public MeasureRange mr;
    Connection conn;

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

    public Counters() {
        
        
        String type = "RVG (G16)";

        connect();
        this.kp = new CountersKP();
        this.mr = new MeasureRange();

        setType(type);
        this.kp.setType(type);
        this.mr.setType(type);

        setChannel(2);
        setUDiameter(50);
        setPressureLeak(20);
        setImpulseCount(14025);

        




        //delete();
        //create();
    }

    private void delete() {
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
        
    }

    private void create() {
        String query;
        
        query = "CREATE CACHED TABLE COUNTERS"
                + "(TYPE CHAR(255),CHANNEL INTEGER,UDIAMETER INTEGER"
                + ",PRESSURELEAK INTEGER,IMPULSECOUNT INTEGER,"
                + "ERROR INTEGER)";
        execQuery(query);
        query = "CREATE CACHED TABLE REFERENCE"
                + "(TYPE CHAR(255),CHANNEL INTEGER,UDIAMETER INTEGER"
                + ",PRESSURELEAK INTEGER,IMPULSECOUNT INTEGER,"
                + "MINIMPULSECOUNT INTEGER)";
        execQuery(query);
        query = "CREATE CACHED TABLE MEASURERANGE"
                + "(TYPE CHAR(255),NUMBER INTEGER,MEASURERANGELOW FLOAT,"
                + "MEASURERANGEHIGH FLOAT, ERROR INTEGER)";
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
    }

    private void execQuery(String string) {
        Statement stat;
        try {
            stat = conn.createStatement();
            stat.executeUpdate(string);
            stat.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getChannel() {
        return Channel;
    }

    public void setChannel(int Channel) {
        this.Channel = Channel;
    }

    
    public int getImpulseCount() {
        return ImpulseCount;
    }

    public void setImpulseCount(int ImpulseCount) {
        this.ImpulseCount = ImpulseCount;
    }

    public int getPressureLeak() {
        return PressureLeak;
    }

    public void setPressureLeak(int PressureLeak) {
        this.PressureLeak = PressureLeak;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }

    public int getUDiameter() {
        return UDiameter;
    }

    public void setUDiameter(int UDiameter) {
        this.UDiameter = UDiameter;
    }
}
