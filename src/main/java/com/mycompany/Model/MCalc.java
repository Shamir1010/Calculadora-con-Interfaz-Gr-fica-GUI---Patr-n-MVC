package com.mycompany.Model;

/**
 *
 * @author Shamir
 */
public class MCalc {
    private int operando1;
    private int operando2;
    private int resultado;
    
        //Constructor vacio, automatico
    public MCalc() {
    }
        //get solo de resultado
    public int getResultado() {
        return resultado;
    }
        //set solo de operando 1 y 2
    public void setOperando1(int operando1) {
        this.operando1 = operando1;
    }

    public void setOperando2(int operando2) {
        this.operando2 = operando2;
    }
    
        //metodos
    public void suma(){
        this.resultado = this.operando1 + this.operando2;
    }
    
    public void resta(){
        this.resultado = this.operando1 - this.operando2;
    }
}