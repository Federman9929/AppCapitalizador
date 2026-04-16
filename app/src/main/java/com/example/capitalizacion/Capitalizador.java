package com.example.capitalizacion;

// Abstracción de un proceso financiero
public class Capitalizador {
    private double capital;
    private double interes;
    private int meses;

    // Constructor para inicializar el objeto
    public Capitalizador(double capital, double interes, int meses) {
        this.capital = capital;
        this.interes = interes;
        this.meses = meses;
    }

    // Lógica para calcular el interés compuesto (Capitalización)
    // Fórmula: Monto = P(1 + i)^n
    public double calcularResultado() {
        double tasaDecimal = interes / 100;
        return capital * Math.pow((1 + tasaDecimal), meses);
    }
}