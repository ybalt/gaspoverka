/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package gaspoverka;

/**
 *
 * @author bes
 */
public class DataAccessException extends Exception {
    private Exception exception;
    public DataAccessException (String message) {
        super(message);
    }
    public DataAccessException (Exception exception) {
        exception = this.exception;
    }
    @Override
    public void printStackTrace()
    {
    exception.printStackTrace();
        }

}
