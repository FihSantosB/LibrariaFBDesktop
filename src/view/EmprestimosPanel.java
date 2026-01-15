package view;

import data.RepositorioMemoria;
import model.Emprestimo;
import model.Item;
import model.Usuario;
import ui.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class EmprestimosPanel extends JPanel {

    // topo (registro)
    private final JComboBox<Usuario> cbUsuario = new JComboBox<>();
    private final JComboBox<Item> cbItem = new JComboBox<>();
    private final JButton btnRegistrar = UITheme.primaryButton("Registrar empréstimo");
    private final JButton btnDevolver = UITheme.primaryButton("Devolver selecionado");

    // tabela
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Usuário", "Item", "Retirada", "Prevista", "Status"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);

    public EmprestimosPanel() {
        setLayout(new BorderLayout(16,16));
        setBackground(UITheme.BG);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(criarTopo(), BorderLayout.NORTH);
        add(criarCentro(), BorderLayout.CENTER);

        btnRegistrar.addActionListener(e -> registrar());
        btnDevolver.addActionListener(e -> devolverSelecionado());

        UITheme.styleTable(table);
        refreshTudo();
    }

    private JComponent criarTopo() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UITheme.BG);
        top.add(UITheme.h1("Empréstimos"), BorderLayout.WEST);
        return top;
    }

    private JComponent criarCentro() {
        JPanel center = new JPanel(new BorderLayout(16,16));
        center.setBackground(UITheme.BG);

        // Card de registro (esquerda)
        JPanel cardRegistro = UITheme.card();
        cardRegistro.setLayout(new BoxLayout(cardRegistro, BoxLayout.Y_AXIS));
        cardRegistro.setPreferredSize(new Dimension(360, 0));

        JLabel t = UITheme.h2("Registrar empréstimo");
        cardRegistro.add(t);
        cardRegistro.add(Box.createVerticalStrut(10));

        cbUsuario.setFont(UITheme.BODY);
        cbItem.setFont(UITheme.BODY);

        cardRegistro.add(field("Usuário", cbUsuario));
        cardRegistro.add(field("Item", cbItem));

        cardRegistro.add(Box.createVerticalStrut(10));

        btnRegistrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btnDevolver.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        cardRegistro.add(btnRegistrar);
        cardRegistro.add(Box.createVerticalStrut(8));
        cardRegistro.add(btnDevolver);

        // Card da tabela (direita)
        JPanel cardTabela = UITheme.card();
        cardTabela.setLayout(new BorderLayout(10,10));
        cardTabela.add(UITheme.h2("Empréstimos cadastrados"), BorderLayout.NORTH);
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
        // combos
        cbUsuario.removeAllItems();
        for (Usuario u : RepositorioMemoria.getInstance().getUsuarios()) {
            cbUsuario.addItem(u);
        }

        cbItem.removeAllItems();
        for (Item i : RepositorioMemoria.getInstance().getItens()) {
            cbItem.addItem(i);
        }

        // tabela
        model.setRowCount(0);
        for (Emprestimo e : RepositorioMemoria.getInstance().getEmprestimos()) {
            model.addRow(new Object[]{
                    e.getEmprestimoId(),
                    e.getUsuario().getNome(),
                    e.getItem().getTitulo(),
                    e.getDataRetirada(),
                    e.getDataDevolucaoPrevista(),
                    e.getStatus()
            });
        }
    }

    private void registrar() {
        try {
            Usuario u = (Usuario) cbUsuario.getSelectedItem();
            Item it = (Item) cbItem.getSelectedItem();

            if (u == null || it == null) {
                JOptionPane.showMessageDialog(this, "Selecione usuário e item.");
                return;
            }

            RepositorioMemoria.getInstance().registrarEmprestimo(u, it);
            JOptionPane.showMessageDialog(this, "Empréstimo registrado!");
            refreshTudo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void devolverSelecionado() {
        try {
            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um empréstimo na tabela.");
                return;
            }

            int id = (Integer) model.getValueAt(row, 0);

            Emprestimo alvo = null;
            for (Emprestimo e : RepositorioMemoria.getInstance().getEmprestimos()) {
                if (e.getEmprestimoId() == id) { alvo = e; break; }
            }
            if (alvo == null) return;

            RepositorioMemoria.getInstance().devolverEmprestimo(alvo);
            JOptionPane.showMessageDialog(this, "Devolução registrada!");
            refreshTudo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
