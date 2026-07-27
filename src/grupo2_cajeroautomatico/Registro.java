/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cajero;

public class Registro {
    private int numero;
    private String tipo;
    private double valor;
    
    public Registro(int numero,String tipo, double valor){
    this.numero = numero;
    this.tipo = tipo;
    this.valor = valor;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return
                "Numero De La Transacion: " + numero + "\n" +
                "Tipo De Transacion: " + tipo + "\n" +
                "Valor: " + valor + "\n" +
                "----------------------";
    }
    
    
    
}

