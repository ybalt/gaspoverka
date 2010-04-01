/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package gaspoverka.data;

import java.util.*;

public class MeasureRange {
    private String Type;
    private int[] Number;
    private float[] MRL;
    private float[] MRH;
    private int[] Error;
    private int MRNUM;


    public MeasureRange(int i)
    {
        this.MRNUM = i;
        this.Number = new int[i];
        this.MRL = new float[i];
        this.MRH = new float[i];
        this.Error = new int[i];
    }

    public Vector getTable(int i) {
        Vector vector = new Vector();
        vector.add(this.getMRH(i));
        vector.add(this.getMRL(i));
        vector.add(this.getError(i));
        return vector;
    }
    public void setMR(int Number, float MRL, float MRH, int Error) {
        this.setNumber(Number ,Number);
        this.setMRL(Number, MRL);
        this.setMRH(Number, MRH);
        this.setError(Number, Error);
    }
    public int getNum() {return this.MRNUM;}
    public int getError(int i) {
        return Error[i-1];
    }

    public void setError(int i, int Error) {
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
