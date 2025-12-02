/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maverickpeoject.gestaoveiculos;

/**
 *
 * @author brunofranca
 */
public final class Carga extends Veiculo implements Calcular {
    private int cargaMax;
    private int tara;

    public Carga() {
        super();
        this.cargaMax = 0;
        this.tara = 0;
    }

    @Override
    public float calcVel(float velocMax) {
        return velocMax * 100000;
    }

    @Override
    public int calcular() {
        return getMotor().getQtdPist() + getMotor().getPotencia() + getQtdRodas() +
                (int)getVelocMax() + cargaMax + tara;
    }

    public int getCargaMax() { return cargaMax; }
    public void setCargaMax(int cargaMax) { this.cargaMax = cargaMax; }

    public int getTara() { return tara; }
    public void setTara(int tara) { this.tara = tara; }
}
