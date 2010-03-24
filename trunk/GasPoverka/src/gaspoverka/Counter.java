package gaspoverka;

import javax.swing.*;

public class Counter extends JPanel {
    private int Channel;
    private String Type;
    private int UDiameter;
    private int PressureLeak;
    private int ImpulseCount;
    private float[] MeasureRangeLow;
    private float[] MeasureRangeHigh;
    private int Error;
    private float[] KPVal;
    private float[] KPErr;
    private int KP;
    private int DI;

    public Counter(String type, int kp, int di)
    {
        setType(type);
        this.KP = kp;
        this.DI = di;
    }
    public Counter(){}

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

    public void write()
    {
        
    }
    public void print()
    {
        System.out.println(getType());
        System.out.println(getChannel());
        System.out.println(getUDiameter());
        System.out.println(getPressureLeak());
        System.out.println(getImpulseCount());
        System.out.println(getError());
    }

    public int getDI() {
        return DI;
    }

    public int getKP() {
        return KP;
    }

    public float getKPErr(int i) {
        if (i<=getKP())
        return KPErr[i];
        else return 0;
    }

    public void setKPErr(int i, float KPErr) {
        if  (i<=getKP())
        this.KPErr[i] = KPErr;
        
    }

    public float getKPVal(int i) {
        if (i<=getKP()) 
        return KPVal[i];
        else return 0;
    }

    public void setKPVal(int i, float KPVal) {
        if (i<=getKP()) 
                this.KPVal[i] = KPVal;
    }

    public float getMeasureRangeHigh(int i) {
        if (i<=getDI())
        return MeasureRangeHigh[i];
        else return 0;
    }

    public void setMeasureRangeHigh(int i, float MeasureRangeHigh) {
        if (i<=getDI())
        this.MeasureRangeHigh[i] = MeasureRangeHigh;
    }
    
    public float getMeasureRangeLow(int i) {
        if (i<=getDI())
        return MeasureRangeLow[i];
        else return 0;
    }

    public void setMeasureRangeLow(int i, float MeasureRangeLow) {
        if (i<=getDI())
        this.MeasureRangeLow[i] = MeasureRangeLow;
    }


    
    
}
