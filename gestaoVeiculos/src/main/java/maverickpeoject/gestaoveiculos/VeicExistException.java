/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maverickpeoject.gestaoveiculos;

/**
 *
 * @author brunofranca
 */
import javax.swing.JOptionPane;

public class VeicExistException extends Exception {
    public VeicExistException() {
        
        JOptionPane.showMessageDialog(null,
                "Já existe um veículo com esta placa",
                "Erro de Duplicidade",
                JOptionPane.ERROR_MESSAGE);
    }
}