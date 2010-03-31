package gaspoverka.data;

import gaspoverka.db.*;

public class Reference {
    private String Type;
    private int Channel;
    private int UDiameter;
    private int PressureLeak;
    private int ImpulseCount;
    public MeasureRange mr;
    private int MinImpulseCount;

    private ReferenceDB db;

    public Reference() {
        db = new gaspoverka.db.ReferenceDB(this);
    }

    public void save()
    {
        db.saveRef();
    }
    public void load(String type) {
        db.loadRef(type);
    }
    public void free()
    {
        this.setType("");
        this.setChannel(0);
        this.setUDiameter(0);
        this.setPressureLeak(0);
        this.setImpulseCount(0);
        this.setMinImpulseCount(0);
        this.mr = null;

    }
    private void createStub() {
        String type = "ЛГЕ-25 (G16РГА)";
        this.mr = new MeasureRange(2);

        setType(type);
        this.mr.setType(type);

        setChannel(1);
        setUDiameter(50);
        setPressureLeak(20);
        setImpulseCount(14025);

        mr.setMR(1, Float.valueOf("25"), Float.valueOf("2.5"), 1);
        mr.setMR(2, Float.valueOf("2.5"), Float.valueOf("1.3"), 2);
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
        this.mr.print();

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
