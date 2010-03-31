/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package gaspoverka.data;

/**
 *
 * @author bes
 */
public class CountersKP {
    private String Type;
    private int[] KP;
    private float[] Value;
    private int[] Error;
    private int KPNUM;

    public int getNum() {
        return this.KPNUM;
    }
    public CountersKP(int i){
        this.KPNUM = i;
        this.KP = new int[i];
        this.Value = new float[i];
        this.Error = new int[i];
    }
    public int getError(int i) {
        return Error[i-1];
    }

    public void setError(int i, int Error) {
        this.Error[i-1] = Error;
    }

    public int getKP(int i) {
        return KP[i-1];
    }
    public void setKP(int KP, float Value, int Error) {
        this.setKP(KP);
        this.setValue(KP, Value);
        this.setError(KP, Error);
    }

    public void setKP(int KP) {
        this.KP[KP-1] = KP;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }

    public float getValue(int i) {
        return Value[i-1];
    }

    public void setValue(int i, float Value) {
        this.Value[i-1] = Value;
    }
    public void print()
    {
        for (int i=1; i<=KPNUM; i++) {
            System.out.print(getKP(i));
            System.out.print("-");
            System.out.print(getValue(i));
            System.out.print("-");
            System.out.print(getError(i));
            System.out.println();
        }
    }

}
