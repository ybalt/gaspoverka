/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gaspoverka;

import java.sql.SQLException;

/**
 *
 * @author Administrator
 */
public class Main {

    /**
     * @param args the command line arguments
     */

    public static void main(String[] args) {
        MainFrame.main(null);

        Db db = null;

        try {
            db = new Db(".\\db\\db_arch");
        } catch (Exception ex1) {
            ex1.printStackTrace();    // could not start db
            return;                   // bye bye
        }

       /*
        try {
        db.update("INSERT INTO txre(channel, type, ud, pd, ic, mic, di, pog) VALUES(1, 'ЛГЕ-25 (G16Р РГА)', 50, 20, 14025, 7012, '25-2,5', 0.25)");
        db.update("INSERT INTO txre(channel, type, ud, pd, ic, mic, di, pog) VALUES(1, 'ЛГЕ-25 (G16Р РГА)', 50, 20, 14025, 7012, '2,5-1,25', 0.5)");
        db.update("INSERT INTO txre(channel, type, ud, pd, ic, mic, di, pog) VALUES(2, 'ЛГЕ-80 (G250 ЛГК-80)', 80, 0, 560, 2240, '25-250', 0.25)");
        db.update("INSERT INTO txre(channel, type, ud, pd, ic, mic, di, pog) VALUES(2, 'ЛГЕ-80 (G250 ЛГК-80)', 80, 0, 560, 2240, '25-12,5', 0.5)");
        } catch (SQLException ex3) {
            ex3.printStackTrace();
        }

        //db.update("")
        try {
        db.query("SELECT * FROM txre");

        db.shutdown();
         } catch (SQLException ex3) {
            ex3.printStackTrace();
        }*/

    }
}


