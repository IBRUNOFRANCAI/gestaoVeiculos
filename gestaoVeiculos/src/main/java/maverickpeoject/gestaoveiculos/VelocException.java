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

public class VelocException extends Exception {
    public VelocException() {
        
        JOptionPane.showMessageDialog(null,
                "A velocidade máxima está fora dos limites brasileiros",
                "Alerta de Velocidade",
                JOptionPane.WARNING_MESSAGE);
    }
}
