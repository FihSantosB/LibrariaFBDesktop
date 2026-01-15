package view;

import data.RepositorioMemoria;
import model.Configuracao;
import ui.UITheme;

import javax.swing.*;
import java.awt.*;

public class ConfigPanel extends JPanel {

    private final JSpinner spPrazoLivros = new JSpinner(new SpinnerNumberModel(7, 1, 365, 1));
    private final JSpinner spPrazoRevistas = new JSpinner(new SpinnerNumberModel(5, 1, 365, 1));
    private final JSpinner spPrazoHqs = new JSpinner(new SpinnerNumberModel(5, 1, 365, 1));

    private final JTextField txtMultaDia = UITheme.textField(10);

    private final JSpinner spLimiteRenov = new JSpinner(new SpinnerNumberModel(1, 0, 10, 1));
    private final JSpinner spLimiteItens = new JSpinner(new SpinnerNumberModel(3, 1, 30, 1));
    private final JSpinner spDiasReserva = new JSpinner(new SpinnerNumberModel(3, 1, 30, 1));

    private final JButton btnSalvar = UITheme.primaryButton("Salvar configurações");

    public ConfigPanel() {
        setLayout(new BorderLayout(16,16));
        setBackground(UITheme.BG);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(criarTopo(), BorderLayout.NORTH);
        add(criarFormulario(), BorderLayout.CENTER);

        btnSalvar.addActionListener(e -> salvar());

        carregar();
    }

    private JComponent criarTopo() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UITheme.BG);
        top.add(UITheme.h1("Configurações"), BorderLayout.WEST);
        return top;
    }

    private JComponent criarFormulario() {
        JPanel card = UITheme.card();
        card.setLayout(new BorderLayout(10,10));

        JLabel subtitulo = UITheme.h2("Parâmetros do sistema");
        card.add(subtitulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.CARD);

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8,8,8,8);
        c.fill = GridBagConstraints.HORIZONTAL;

        int y = 0;

        // Prazo livros
        c.gridx=0; c.gridy=y; c.weightx=0;
        form.add(labelMuted("Prazo empréstimo (Livros)"), c);
        c.gridx=1; c.weightx=1;
        spPrazoLivros.setFont(UITheme.BODY);
        form.add(spPrazoLivros, c);
        y++;

        // Prazo revistas
        c.gridx=0; c.gridy=y; c.weightx=0;
        form.add(labelMuted("Prazo empréstimo (Revistas)"), c);
        c.gridx=1; c.weightx=1;
        spPrazoRevistas.setFont(UITheme.BODY);
        form.add(spPrazoRevistas, c);
        y++;

        // Prazo HQs
        c.gridx=0; c.gridy=y; c.weightx=0;
        form.add(labelMuted("Prazo empréstimo (HQs)"), c);
        c.gridx=1; c.weightx=1;
        spPrazoHqs.setFont(UITheme.BODY);
        form.add(spPrazoHqs, c);
        y++;

        // Multa por dia
        c.gridx=0; c.gridy=y; c.weightx=0;
        form.add(labelMuted("Multa por dia (R$)"), c);
        c.gridx=1; c.weightx=1;
        form.add(txtMultaDia, c);
        y++;

        // Limite renovações
        c.gridx=0; c.gridy=y; c.weightx=0;
        form.add(labelMuted("Limite de renovações"), c);
        c.gridx=1; c.weightx=1;
        spLimiteRenov.setFont(UITheme.BODY);
        form.add(spLimiteRenov, c);
        y++;

        // Limite itens por usuário
        c.gridx=0; c.gridy=y; c.weightx=0;
        form.add(labelMuted("Limite de itens por usuário"), c);
        c.gridx=1; c.weightx=1;
        spLimiteItens.setFont(UITheme.BODY);
        form.add(spLimiteItens, c);
        y++;

        // Dias reserva
        c.gridx=0; c.gridy=y; c.weightx=0;
        form.add(labelMuted("Dias para reserva expirar"), c);
        c.gridx=1; c.weightx=1;
        spDiasReserva.setFont(UITheme.BODY);
        form.add(spDiasReserva, c);
        y++;

        card.add(form, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(UITheme.CARD);
        btnSalvar.setPreferredSize(new Dimension(220, 42));
        bottom.add(btnSalvar);
        card.add(bottom, BorderLayout.SOUTH);

        return card;
    }

    private JLabel labelMuted(String text) {
        JLabel l = new JLabel(text);
        l.setFont(UITheme.LABEL);
        l.setForeground(UITheme.MUTED);
        return l;
    }

    private void carregar() {
        Configuracao cfg = RepositorioMemoria.getInstance().getConfiguracao();

        spPrazoLivros.setValue(cfg.getPrazoEmprestimoLivros());
        spPrazoRevistas.setValue(cfg.getPrazoEmprestimoRevistas());
        spPrazoHqs.setValue(cfg.getPrazoEmprestimoHqs());

        txtMultaDia.setText(String.valueOf(cfg.getValorMultaDia()));

        spLimiteRenov.setValue(cfg.getLimiteRenovacoes());
        spLimiteItens.setValue(cfg.getLimiteItensUsuario());
        spDiasReserva.setValue(cfg.getDiasReserva());
    }

    private void salvar() {
        try {
            int prazoLivros = (Integer) spPrazoLivros.getValue();
            int prazoRevistas = (Integer) spPrazoRevistas.getValue();
            int prazoHqs = (Integer) spPrazoHqs.getValue();

            double multaDia = Double.parseDouble(txtMultaDia.getText().trim());

            int limRen = (Integer) spLimiteRenov.getValue();
            int limItens = (Integer) spLimiteItens.getValue();
            int diasRes = (Integer) spDiasReserva.getValue();

            RepositorioMemoria.getInstance().atualizarConfiguracao(
                    prazoLivros, prazoRevistas, prazoHqs, multaDia, limRen, limItens, diasRes
            );

            JOptionPane.showMessageDialog(this, "Configurações salvas!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
