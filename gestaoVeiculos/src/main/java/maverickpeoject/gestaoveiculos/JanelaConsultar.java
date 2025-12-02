/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maverickpeoject.gestaoveiculos;

/**
 *
 * @author brunofranca
 */
import javax.swing.*;
import java.awt.*;

public class JanelaConsultar extends JFrame {
    private String tipo;
    private JTextField txtPlacaBusca = new JTextField(15);
    private JLabel lblResultado = new JLabel("<html><i>Os dados aparecerão aqui...</i></html>");

    public JanelaConsultar(String tipo) {
        this.tipo = tipo;
        setTitle("Consultar / Excluir " + tipo);
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelTopo = new JPanel();
        panelTopo.add(new JLabel("Informe a Placa:"));
        panelTopo.add(txtPlacaBusca);
        JButton btnConsultar = new JButton("Consultar");
        panelTopo.add(btnConsultar);

        add(panelTopo, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel();
        panelCentro.setBorder(BorderFactory.createTitledBorder("Dados do Veículo"));
        panelCentro.add(lblResultado);
        add(panelCentro, BorderLayout.CENTER);

        JPanel panelBotoes = new JPanel();
        JButton btnExcluir = new JButton("Excluir");
        JButton btnSair = new JButton("Sair");
        panelBotoes.add(btnExcluir);
        panelBotoes.add(btnSair);
        add(panelBotoes, BorderLayout.SOUTH);

        btnConsultar.addActionListener(e -> consultar());
        btnExcluir.addActionListener(e -> excluir());
        btnSair.addActionListener(e -> dispose());
    }

    private void consultar() {
        String placa = txtPlacaBusca.getText();
        boolean achou = false;
        StringBuilder sb = new StringBuilder("<html>");

        if (tipo.equals("Passeio")) {
            for (Passeio p : Teste.bd.getListaPasseio()) {
                if (p.getPlaca().equalsIgnoreCase(placa)) {
                    sb.append("<b>Placa:</b> ").append(p.getPlaca()).append("<br>");
                    sb.append("<b>Marca:</b> ").append(p.getMarca()).append("<br>");
                    sb.append("<b>Modelo:</b> ").append(p.getModelo()).append("<br>");
                    sb.append("<b>Veloc. Max:</b> ").append(p.getVelocMax()).append(" Km/h<br>");
                    sb.append("<b>Passageiros:</b> ").append(p.getQtdPassageiros());
                    achou = true; break;
                }
            }
        } else {
            for (Carga c : Teste.bd.getListaCarga()) {
                if (c.getPlaca().equalsIgnoreCase(placa)) {
                    sb.append("<b>Placa:</b> ").append(c.getPlaca()).append("<br>");
                    sb.append("<b>Marca:</b> ").append(c.getMarca()).append("<br>");
                    sb.append("<b>Modelo:</b> ").append(c.getModelo()).append("<br>");
                    sb.append("<b>Carga Max:</b> ").append(c.getCargaMax()).append("<br>");
                    sb.append("<b>Tara:</b> ").append(c.getTara());
                    achou = true; break;
                }
            }
        }
        sb.append("</html>");

        if(achou) lblResultado.setText(sb.toString());
        else lblResultado.setText("<html><font color='red'>Veículo não encontrado.</font></html>");
    }

    private void excluir() {
        String placa = txtPlacaBusca.getText();
        boolean removeu;

        if (tipo.equals("Passeio")) {
            removeu = Teste.bd.getListaPasseio().removeIf(p -> p.getPlaca().equalsIgnoreCase(placa));
        } else {
            removeu = Teste.bd.getListaCarga().removeIf(c -> c.getPlaca().equalsIgnoreCase(placa));
        }

        if(removeu) {
            JOptionPane.showMessageDialog(this, "Veículo excluído com sucesso.");
            lblResultado.setText("");
            txtPlacaBusca.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Veículo não encontrado para exclusão.");
        }
    }
}
