package view;

import data.RepositorioMemoria;
import model.Emprestimo;
import model.Multa;
import model.Usuario;
import ui.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MultasPanel extends JPanel {

    // registro
    private final JComboBox<Usuario> cbUsuario = new JComboBox<>();
    private final JComboBox<Emprestimo> cbEmprestimo = new JComboBox<>();
    private final JTextField txtValor = UITheme.textField(10);
    private final JTextField txtMotivo = UITheme.textField(14);
    private final JButton btnRegistrar = UITheme.primaryButton("Registrar multa");

    // tabela
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Usuário", "Empréstimo", "Valor", "Status", "Data"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);

    public MultasPanel() {
        setLayout(new BorderLayout(16,16));
        setBackground(UITheme.BG);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(criarTopo(), BorderLayout.NORTH);
        add(criarCentro(), BorderLayout.CENTER);

        txtValor.setText("10.00");
        txtMotivo.setText("Atraso");

        btnRegistrar.addActionListener(e -> registrar());

        UITheme.styleTable(table);
        refreshTudo();
    }

    private JComponent criarTopo() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UITheme.BG);
        top.add(UITheme.h1("Multas"), BorderLayout.WEST);
        return top;
    }

    private JComponent criarCentro() {
        JPanel center = new JPanel(new BorderLayout(16,16));
        center.setBackground(UITheme.BG);

        // Card de registro (esquerda)
        JPanel cardRegistro = UITheme.card();
        cardRegistro.setLayout(new BoxLayout(cardRegistro, BoxLayout.Y_AXIS));
        cardRegistro.setPreferredSize(new Dimension(360, 0));

        cardRegistro.add(UITheme.h2("Registrar multa"));
        cardRegistro.add(Box.createVerticalStrut(10));

        cbUsuario.setFont(UITheme.BODY);
        cbEmprestimo.setFont(UITheme.BODY);

        cardRegistro.add(field("Usuário", cbUsuario));
        cardRegistro.add(field("Empréstimo (opcional)", cbEmprestimo));
        cardRegistro.add(field("Valor (R$)", txtValor));
        cardRegistro.add(field("Motivo", txtMotivo));

        cardRegistro.add(Box.createVerticalStrut(10));
        btnRegistrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        cardRegistro.add(btnRegistrar);

        // Card da tabela (direita)
        JPanel cardTabela = UITheme.card();
        cardTabela.setLayout(new BorderLayout(10,10));
        cardTabela.add(UITheme.h2("Multas cadastradas"), BorderLayout.NORTH);
        cardTabela.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnAtualizar = new JButton("Atualizar");
        btnAtualizar.setFont(UITheme.BODY);
        btnAtualizar.addActionListener(e -> refreshTudo());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(UITheme.CARD);
        bottom.add(btnAtualizar);
        cardTabela.add(bottom, BorderLayout.SOUTH);

        center.add(cardRegistro, BorderLayout.WEST);
        center.add(cardTabela, BorderLayout.CENTER);

        return center;
    }

    private JPanel field(String label, JComponent comp) {
        JPanel p = new JPanel(new BorderLayout(6,6));
        p.setBackground(UITheme.CARD);
        JLabel l = new JLabel(label);
        l.setFont(UITheme.LABEL);
        l.setForeground(UITheme.MUTED);
        p.add(l, BorderLayout.NORTH);
        p.add(comp, BorderLayout.CENTER);
        p.setBorder(BorderFactory.createEmptyBorder(6,0,6,0));
        return p;
    }

    private void refreshTudo() {
        cbUsuario.removeAllItems();
        for (Usuario u : RepositorioMemoria.getInstance().getUsuarios()) cbUsuario.addItem(u);

        cbEmprestimo.removeAllItems();
        cbEmprestimo.addItem(null); // opcional
        for (Emprestimo e : RepositorioMemoria.getInstance().getEmprestimos()) cbEmprestimo.addItem(e);

        model.setRowCount(0);
        for (Multa m : RepositorioMemoria.getInstance().getMultas()) {
            String empInfo = (m.getEmprestimo() != null)
                    ? ("#" + m.getEmprestimo().getEmprestimoId())
                    : "-";

            model.addRow(new Object[]{
                    m.getMultaId(),
                    m.getUsuario().getNome(),
                    empInfo,
                    m.getValor(),
                    m.getStatus(),
                    m.getDataGeracao()
            });
        }
    }

    private void registrar() {
        try {
            Usuario u = (Usuario) cbUsuario.getSelectedItem();
            Emprestimo e = (Emprestimo) cbEmprestimo.getSelectedItem();

            if (u == null) {
                JOptionPane.showMessageDialog(this, "Selecione um usuário.");
                return;
            }

            double valor = Double.parseDouble(txtValor.getText().trim().replace(",", "."));
            String motivo = txtMotivo.getText().trim();
            if (motivo.isEmpty()) motivo = "Multa";

            RepositorioMemoria.getInstance().registrarMulta(u, e, valor, motivo);
            JOptionPane.showMessageDialog(this, "Multa registrada!");
            refreshTudo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
