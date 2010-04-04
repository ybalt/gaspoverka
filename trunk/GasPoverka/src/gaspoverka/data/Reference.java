package gaspoverka.data;

import gaspoverka.db.*;
import java.util.*;

public class Reference {

    private String Type;
    private int Channel;
    private int UDiameter;
    private int PressureLeak;
    private int ImpulseCount;
    private int MinImpulseCount;
    private ReferenceDB db;
    private static MeasureRange mr;

    public Reference() {
        db = new ReferenceDB(this);
        mr = new MeasureRange();
    }

    public void save() {
        db.save();
    }

    public void load(String type) {
        db.load(type);
    }

    public void loadFirst() {
        Vector v = db.getList();
        load(String.valueOf(v.get(0)));
    }

    public String[] getList() {
        String[] str = new String[db.getList().size()];
        for (int i = 0; i < db.getList().size(); i++) {
            str[i] = String.valueOf(db.getList().get(i));
        }
        return str;

    }

    public String getFirst() {
        Vector v = db.getList();
        return String.valueOf(v.get(0));
    }

    public void free() {
        this.setType("");
        this.setChannel(0);
        this.setUDiameter(0);
        this.setPressureLeak(0);
        this.setImpulseCount(0);
        this.setMinImpulseCount(0);
    }

    public MeasureRange getMR() {
        return mr;
    }

    public void createStub() {
        String type = "ЛГЕ-25 (G16РГА)";
        mr = new MeasureRange();
        mr.setNum(2);

        setType(type);
        mr.setType(type);

        setChannel(1);
        setUDiameter(50);
        setPressureLeak(20);
        setImpulseCount(14025);
        setMinImpulseCount(7012);

        mr.setMR(1, Float.valueOf("25"), Float.valueOf("2.5"), Float.valueOf("0.25"));
        mr.setMR(2, Float.valueOf("2.5"), Float.valueOf("1.25"), Float.valueOf("0.5"));
        db.save();

        type = "ЛГЕ-80 (G250 ЛГК80)";
        mr = new MeasureRange();
        mr.setNum(2);

        setType(type);
        mr.setType(type);

        setChannel(2);
        setUDiameter(80);
        setPressureLeak(250);
        setImpulseCount(560);
        setMinImpulseCount(2240);

        mr.setMR(1, Float.valueOf("25"), Float.valueOf("250"), Float.valueOf("0.25"));
        mr.setMR(2, Float.valueOf("25"), Float.valueOf("12.5"), Float.valueOf("0.5"));
        db.save();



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


    }

    public int getMinImpulseCount() {
        return MinImpulseCount;
    }

    public void setMinImpulseCount(int MinImpulseCount) {
        this.MinImpulseCount = MinImpulseCount;
    }

    public int getChannel() {
        return Channel;
    }

    public void setChannel(int Channel) {
        this.Channel = Channel;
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

    public int getImpulseCount() {
        return ImpulseCount;
    }

    public void setImpulseCount(int ImpulseCount) {
        this.ImpulseCount = ImpulseCount;
    }
}
