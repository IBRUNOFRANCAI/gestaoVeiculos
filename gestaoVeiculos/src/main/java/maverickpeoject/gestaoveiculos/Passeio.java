/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maverickpeoject.gestaoveiculos;

/**
 *
 * @author brunofranca
 */
public final class Passeio extends Veiculo implements Calcular {
    private int qtdPassageiros;

    public Passeio() {
        super();
        this.qtdPassageiros = 0;
    }

    @Override
    public float calcVel(float velocMax) {
        return velocMax * 1000;
    }

    @Override
    public int calcular() {
        return getPlaca().length() + getMarca().length() + getModelo().length() + getCor().length();
    }

    public int getQtdPassageiros() { return qtdPassageiros; }
    public void setQtdPassageiros(int qtdPassageiros) { this.qtdPassageiros = qtdPassageiros; }
}
