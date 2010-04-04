package gaspoverka.data;

import java.util.*;
import gaspoverka.db.*;

public class Counters {

    private String Type;
    private int Channel;
    private int UDiameter;
    private int PressureLeak;
    private int ImpulseCount;
    private static CountersKP kp;
    private static MeasureRange mr;
    private CountersDB db;

    public Counters() {
        db = new gaspoverka.db.CountersDB(this);
        kp = new CountersKP(5);
        mr = new MeasureRange();
    }

    public void save() {
        db.save();
    }

    public String[] getList() {
        String[] str = new String[db.getList().size()];
        for (int i = 0; i < db.getList().size(); i++) {
            str[i] = String.valueOf(db.getList().get(i));
        }
        return str;

    }

    public void load(String type) {
        db.load(type);
    }

    public void loadFirst() {
        Vector v = db.getList();
        load(String.valueOf(v.get(0)));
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
        kp = null;
        mr = null;

    }

    public void tabl()
    {
        db.deleteTables();
        db.createTables();
    }

    public CountersKP getKP() {
        return kp;
    }

    public MeasureRange getMR() {
        return mr;
    }

    public void createStub() {
        String type = "RVG (G25)";
        kp = new CountersKP(5);
        mr = new MeasureRange();
        mr.setNum(3);

        setType(type);
        kp.setType(type);
        mr.setType(type);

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
        //mr.setMR(4, Float.valueOf("25"), Float.valueOf("2.5"), 2);
        db.save();


        type = "RVG (G40)";
        kp = new CountersKP(5);
        mr = new MeasureRange();
        mr.setNum(3);

        setType(type);
        kp.setType(type);
        mr.setType(type);

        setChannel(2);
        setUDiameter(50);
        setPressureLeak(120);
        setImpulseCount(14025);

        kp.setKP(1, Float.valueOf("3"), 2);
        kp.setKP(2, Float.valueOf("6.5"), 1);
        kp.setKP(3, Float.valueOf("13"), 1);
        kp.setKP(4, Float.valueOf("32.5"), 1);
        kp.setKP(5, Float.valueOf("65"), 1);

        mr.setMR(1, Float.valueOf("65"), Float.valueOf("6.5"), 1);
        mr.setMR(2, Float.valueOf("6.5"), Float.valueOf("3"), 2);
        mr.setMR(3, Float.valueOf("6.5"), Float.valueOf("1.3"), 2);
        //mr.setMR(4, Float.valueOf("25"), Float.valueOf("2.5"), 2);
        db.save();


        type = "RVG (G65)";
        kp = new CountersKP(5);
        mr = new MeasureRange();
        mr.setNum(4);

        setType(type);
        kp.setType(type);
        mr.setType(type);

        setChannel(2);
        setUDiameter(50);
        setPressureLeak(260);
        setImpulseCount(14025);

        kp.setKP(1, Float.valueOf("5"), 2);
        kp.setKP(2, Float.valueOf("10"), 1);
        kp.setKP(3, Float.valueOf("20"), 1);
        kp.setKP(4, Float.valueOf("50"), 1);
        kp.setKP(5, Float.valueOf("100"), 1);

        mr.setMR(1, Float.valueOf("100"), Float.valueOf("10"), 1);
        mr.setMR(2, Float.valueOf("10"), Float.valueOf("5"), 2);
        mr.setMR(3, Float.valueOf("10"), Float.valueOf("2"), 2);
        mr.setMR(4, Float.valueOf("10"), Float.valueOf("1"), 2);
        db.save();

        type = "RVG (G100)";
        kp = new CountersKP(5);
        mr = new MeasureRange();
        mr.setNum(4);

        setType(type);
        kp.setType(type);
        mr.setType(type);

        setChannel(2);
        setUDiameter(80);
        setPressureLeak(160);
        setImpulseCount(7528);

        kp.setKP(1, Float.valueOf("8"), 2);
        kp.setKP(2, Float.valueOf("16"), 1);
        kp.setKP(3, Float.valueOf("32"), 1);
        kp.setKP(4, Float.valueOf("80"), 1);
        kp.setKP(5, Float.valueOf("160"), 1);

        mr.setMR(1, Float.valueOf("160"), Float.valueOf("16"), 1);
        mr.setMR(2, Float.valueOf("16"), Float.valueOf("8"), 2);
        mr.setMR(3, Float.valueOf("16"), Float.valueOf("3"), 2);
        mr.setMR(4, Float.valueOf("16"), Float.valueOf("1.6"), 2);
        db.save();

        type = "RVG (G160)";
        kp = new CountersKP(5);
        mr = new MeasureRange();
        mr.setNum(4);

        setType(type);
        kp.setType(type);
        mr.setType(type);

        setChannel(2);
        setUDiameter(80);
        setPressureLeak(250);
        setImpulseCount(3882);

        kp.setKP(1, Float.valueOf("13"), 2);
        kp.setKP(2, Float.valueOf("25"), 1);
        kp.setKP(3, Float.valueOf("50"), 1);
        kp.setKP(4, Float.valueOf("125"), 1);
        kp.setKP(5, Float.valueOf("250"), 1);

        mr.setMR(1, Float.valueOf("250"), Float.valueOf("25"), 1);
        mr.setMR(2, Float.valueOf("25"), Float.valueOf("13"), 2);
        mr.setMR(3, Float.valueOf("25"), Float.valueOf("5"), 2);
        mr.setMR(4, Float.valueOf("25"), Float.valueOf("2.5"), 2);
        db.save();

        type = "RVG (G250)";
        kp = new CountersKP(5);
        mr = new MeasureRange();
        mr.setNum(4);

        setType(type);
        kp.setType(type);
        mr.setType(type);

        setChannel(2);
        setUDiameter(100);
        setPressureLeak(250);
        setImpulseCount(3178);

        kp.setKP(1, Float.valueOf("20"), 2);
        kp.setKP(2, Float.valueOf("40"), 1);
        kp.setKP(3, Float.valueOf("80"), 1);
        kp.setKP(4, Float.valueOf("200"), 1);
        kp.setKP(5, Float.valueOf("400"), 1);

        mr.setMR(1, Float.valueOf("400"), Float.valueOf("40"), 1);
        mr.setMR(2, Float.valueOf("40"), Float.valueOf("20"), 2);
        mr.setMR(3, Float.valueOf("25"), Float.valueOf("8"), 2);
        mr.setMR(4, Float.valueOf("25"), Float.valueOf("4"), 2);
        db.save();

        type = "СГ-100";
        kp = new CountersKP(5);
        mr = new MeasureRange();
        mr.setNum(3);

        setType(type);
        kp.setType(type);
        mr.setType(type);

        setChannel(2);
        setUDiameter(50);
        setPressureLeak(800);
        setImpulseCount(5600);

        kp.setKP(1, Float.valueOf("5"), 4);
        kp.setKP(2, Float.valueOf("10"), 2);
        kp.setKP(3, Float.valueOf("20"), 2);
        kp.setKP(4, Float.valueOf("48.5"), 1);
        kp.setKP(5, Float.valueOf("97"), 1);

        mr.setMR(1, Float.valueOf("100"), Float.valueOf("20"), 1);
        mr.setMR(2, Float.valueOf("20"), Float.valueOf("10"), 2);
        mr.setMR(3, Float.valueOf("10"), Float.valueOf("5"), 4);
        //mr.setMR(4, Float.valueOf("25"), Float.valueOf("4"), 2);
        db.save();

        type = "СГ-200";
        kp = new CountersKP(5);
        mr = new MeasureRange();
        mr.setNum(3);

        setType(type);
        kp.setType(type);
        mr.setType(type);

        setChannel(2);
        setUDiameter(80);
        setPressureLeak(800);
        setImpulseCount(560);

        kp.setKP(1, Float.valueOf("10"), 4);
        kp.setKP(2, Float.valueOf("20"), 2);
        kp.setKP(3, Float.valueOf("40"), 2);
        kp.setKP(4, Float.valueOf("97"), 1);
        kp.setKP(5, Float.valueOf("194"), 1);

        mr.setMR(1, Float.valueOf("200"), Float.valueOf("40"), 1);
        mr.setMR(2, Float.valueOf("40"), Float.valueOf("20"), 2);
        mr.setMR(3, Float.valueOf("20"), Float.valueOf("10"), 4);
        //mr.setMR(4, Float.valueOf("25"), Float.valueOf("4"), 2);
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
        this.kp.print();
        //this.mr.print();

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
