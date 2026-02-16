package com.mycompany.Controller;

import com.mycompany.Model.MCalc;
import com.mycompany.View.VCalc;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author USER
 */
public class CtrCalc implements ActionListener{
    
    private VCalc vcalc;
    private MCalc mcalc;
        //constructor editado
    public CtrCalc(VCalc vcalc, MCalc mcalc) {
        this.vcalc = vcalc;
        this.mcalc = mcalc;
        this.vcalc.btnResta.addActionListener(this);
        this.vcalc.btnSuma.addActionListener(this);
    }
        //para que se abra una ventada del registro
    public void iniciar(){
        vcalc.setVisible(true); //sin esto no se lanza la ventana
        vcalc.setTitle("Calculadora");
        vcalc.setLocationRelativeTo(null);
        
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        mcalc.setOperando1(Integer.parseInt(vcalc.txtOperando1.getText()));
        mcalc.setOperando2(Integer.parseInt(vcalc.txtOperando2.getText()));
        
        if(e.getSource() == vcalc.btnSuma){
            mcalc.suma();
            vcalc.txtResultado.setText(String.valueOf(mcalc.getResultado()));
        }
        if(e.getSource() == vcalc.btnResta){
            mcalc.resta();
            vcalc.txtResultado.setText(String.valueOf(mcalc.getResultado()));
        }
    }
    
}
