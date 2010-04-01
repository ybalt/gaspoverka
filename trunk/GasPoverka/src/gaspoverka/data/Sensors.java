package gaspoverka.data;

import gaspoverka.db.*;

public class Sensors {
    private String Type;
    private int Channel;
    private float MRL;
    private float MRH;
    private int Error;
    private String InfoOut;

    private SensorsDB db;

    public void save() {
        db.save();
    }

    public void load(String type) {
        db.load(type);
    }

    public int getChannel() {
        return Channel;
    }

    public void setChannel(int Channel) {
        this.Channel = Channel;
    }

    public int getError() {
        return Error;
    }

    public void setError(int Error) {
        this.Error = Error;
    }

    public float getMRH() {
        return MRH;
    }

    public void setMRH(float MRH) {
        this.MRH = MRH;
    }

    public float getMRL() {
        return MRL;
    }

    public void setMRL(float MRL) {
        this.MRL = MRL;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }


    public String getInfoOut() {
        return InfoOut;
    }

    public void setInfoOut(String InfoOut) {
        this.InfoOut = InfoOut;
    }
}
