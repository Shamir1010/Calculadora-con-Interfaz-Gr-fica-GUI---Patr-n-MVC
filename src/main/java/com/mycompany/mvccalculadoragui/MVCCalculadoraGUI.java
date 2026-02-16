/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mvccalculadoragui;

import com.mycompany.Controller.CtrCalc;
import com.mycompany.Model.MCalc;
import com.mycompany.View.VCalc;

/**
 *
 * @author USER
 */
public class MVCCalculadoraGUI {

    public static void main(String[] args) {
        MCalc mcalc = new MCalc();
        VCalc vcalc = new VCalc();
        CtrCalc ctr = new CtrCalc(vcalc, mcalc);
        ctr.iniciar();
    }
}
