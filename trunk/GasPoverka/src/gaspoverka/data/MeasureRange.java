package gaspoverka.data;

import java.util.*;

public class MeasureRange {

    private String Type;
    private int[] Number;
    private float[] MRL;
    private float[] MRH;
    private float[] Error;
    private int MRNUM;
    
    public MeasureRange()
    {
        
    }

    public Vector getTable() {
        Vector vector = new Vector();
        for (int i=1; i<=MRNUM; i++) {
                Vector row = new Vector();
                row.add(this.getMRH(i));
                row.add(this.getMRL(i));
                row.add(this.getError(i));
                vector.add(row);
            }
        return vector;
    }
    public int getNum() {return this.MRNUM;}

    public void setNum(int num) {
        this.MRNUM = num;
        Number = new int[num];
        MRL = new float[num];
        MRH = new float[num];
        Error = new float[num];
    }
    public void setMR(int Number, float MRH, float MRL, float Error) {
        setNumber(Number, Number);
        setMRH(Number, MRH);
        setMRL(Number, MRL);
        setError(Number, Error);
    }
    public float getError(int i) {
        return Error[i-1];
    }

    public void setError(int i, float Error) {
        this.Error[i-1] = Error;
    }

    public float getMRH(int i) {
       return MRH[i-1];
    }

    public void setMRH(int i, float MRH) {
        this.MRH[i-1] = MRH;
    }

    public float getMRL(int i) {
        return MRL[i-1];
    }

    public void setMRL(int i, float MRL) {
        this.MRL[i-1] = MRL;
    }

    public int getNumber(int i) {
        return Number[i-1];
    }

    public void setNumber(int i, int Number) {
        this.Number[i-1] = Number;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }

    

    public void print()
    {
        for (int i=1; i<=MRNUM; i++) {
            System.out.print(getNumber(i));
            System.out.print(" ");
            System.out.print(getMRL(i));
            System.out.print("-");
            System.out.print(getMRH(i));
            System.out.print(" ");
            System.out.print(getError(i));
            System.out.println();
        }
    }
    
}
