/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package gaspoverka.data;

/**
 *
 * @author bes
 */
public class MeasureRange {
    private String Type;
    private int Number;
    private float MRL;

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

    public MeasureRange(){  }

    public float getMRL() {
        return MRL;
    }

    public void setMRL(float MRL) {
        this.MRL = MRL;
    }

    public int getNumber() {
        return Number;
    }

    public void setNumber(int Number) {
        this.Number = Number;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }
    private float MRH;
    private int Error;
}
