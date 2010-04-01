package gaspoverka.data;

import java.util.*;
import gaspoverka.db.*;

public class Counters extends Observable {

    private String Type;
    private int Channel;
    private int UDiameter;
    private int PressureLeak;
    private int ImpulseCount;
    public CountersKP kp;
    public MeasureRange mr;
    private CountersDB db;

    public Counters() {
        db = new gaspoverka.db.CountersDB(this);
        notifyObservers();
        //createStub();
        //save();
    }

    public void save() {
        db.saveCounter();
    }

    public void load(String type) {
        db.loadCounter(type);
        notifyObservers();
    }

    public void free() {
        this.setType("");
        this.setChannel(0);
        this.setUDiameter(0);
        this.setPressureLeak(0);
        this.setImpulseCount(0);
        this.kp = null;
        this.mr = null;
        notifyObservers();
    }

    private void createStub() {
        String type = "RVG (G25)";
        this.kp = new CountersKP(5);
        this.mr = new MeasureRange(3);

        setType(type);
        this.kp.setType(type);
        this.mr.setType(type);

        setChannel(2);
        setUDiameter(50);
        setPressureLeak(50);
        setImpulseCount(14025);

        kp.setKP(1, Float.valueOf("2"), 2);
        kp.setKP(2, Float.valueOf("4"), 1);
        kp.setKP(3, Float.valueOf("8"), 1);
        kp.setKP(4, Float.valueOf("20"), 1);
        kp.setKP(5, Float.valueOf("40"), 1);

        mr.setMR(1, Float.valueOf("40"), Float.valueOf("4"), 1);
        mr.setMR(2, Float.valueOf("4"), Float.valueOf("2"), 2);
        mr.setMR(3, Float.valueOf("4"), Float.valueOf("0.8"), 2);
    }

    private void print() {
        System.out.print(this.getType());
        System.out.print("-");
        System.out.print(this.getChannel());
        System.out.print("-");
        System.out.print(this.getUDiameter());
        System.out.print("-");
        System.out.print(this.getPressureLeak());
        System.out.print("-");
        System.out.print(this.getImpulseCount());
        System.out.println();
        this.kp.print();
        this.mr.print();

    }

    public int getChannel() {
        return Channel;
    }

    public void setChannel(int Channel) {
        this.Channel = Channel;
        notifyObservers();
    }

    public int getImpulseCount() {
        return ImpulseCount;
    }

    public void setImpulseCount(int ImpulseCount) {
        this.ImpulseCount = ImpulseCount;
        notifyObservers();
    }

    public int getPressureLeak() {
        return PressureLeak;
    }

    public void setPressureLeak(int PressureLeak) {
        this.PressureLeak = PressureLeak;
        notifyObservers();
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
        notifyObservers();
    }

    public int getUDiameter() {
        return UDiameter;
    }

    public void setUDiameter(int UDiameter) {
        this.UDiameter = UDiameter;
        notifyObservers();
    }
}
