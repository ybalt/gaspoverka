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
    private int KP;
    private float Value;
    private int Error;

    public int getError() {
        return Error;
    }

    public void setError(int Error) {
        this.Error = Error;
    }

    public int getKP() {
        return KP;
    }

    public void setKP(int KP) {
        this.KP = KP;
    }

    public String getType() {
        return Type;
    }

    public void setType(String Type) {
        this.Type = Type;
    }

    public float getValue() {
        return Value;
    }

    public void setValue(float Value) {
        this.Value = Value;
    }
    

}
