/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maverickpeoject.gestaoveiculos;

/**
 *
 * @author brunofranca
 */
import java.util.ArrayList;
import java.util.List;

public class BDVeiculos {
    private List<Passeio> listaPasseio;
    private List<Carga> listaCarga;

    public BDVeiculos() {
        listaPasseio = new ArrayList<Passeio>();
        listaCarga = new ArrayList<Carga>();
    }

    public List<Passeio> getListaPasseio() { return listaPasseio; }
    public List<Carga> getListaCarga() { return listaCarga; }
}
