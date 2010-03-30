package gaspoverka;

import java.sql.*;

public class CounterDataAccess {
    private Connection conn;
    private PreparedStatement sqlFind;

    private PreparedStatement sqlInsertType;
    private PreparedStatement sqlInsertChannel;
    private PreparedStatement sqlInsertUDiameter;
    private PreparedStatement sqlInsertPressureLeak;
    private PreparedStatement sqlInsertImpulseCount;
    private PreparedStatement sqlInsertError;

    private PreparedStatement sqlUpdateType;
    private PreparedStatement sqlUpdateChannel;
    private PreparedStatement sqlUpdateUDiameter;
    private PreparedStatement sqlUpdatePressureLeak;
    private PreparedStatement sqlUpdateImpulseCount;
    private PreparedStatement sqlUpdateError;

    private PreparedStatement sqlDeleteType;
    private PreparedStatement sqlDeleteChannel;
    private PreparedStatement sqlDeleteUDiameter;
    private PreparedStatement sqlDeletePressureLeak;
    private PreparedStatement sqlDeleteImpulseCount;
    private PreparedStatement sqlDeleteError;

    public CounterDataAccess() throws Exception {



    }


    
    public void close(){};
}
