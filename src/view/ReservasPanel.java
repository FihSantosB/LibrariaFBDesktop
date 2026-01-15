package view;

import data.RepositorioMemoria;
import model.Item;
import model.Reserva;
import model.Usuario;
import ui.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReservasPanel extends JPanel {

    // registro
    private final JComboBox<Usuario> cbUsuario = new JComboBox<>();
    private final JComboBox<Item> cbItem = new JComboBox<>();
    private final JButton btnReservar = UITheme.primaryButton("Registrar reserva");
    private final JButton btnCancelar = UITheme.primaryButton("Cancelar selecionada");

    // tabela
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Usuário", "Item", "Data", "Status"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);

    public ReservasPanel() {
        setLayout(new BorderLayout(16,16));
        setBackground(UITheme.BG);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(criarTopo(), BorderLayout.NORTH);
        add(criarCentro(), BorderLayout.CENTER);

        btnReservar.addActionListener(e -> reservar());
        btnCancelar.addActionListener(e -> cancelarSelecionada());

        UITheme.styleTable(table);
        refreshTudo();
    }

    private JComponent criarTopo() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UITheme.BG);
        top.add(UITheme.h1("Reservas"), BorderLayout.WEST);
        return top;
    }

    private JComponent criarCentro() {
        JPanel center = new JPanel(new BorderLayout(16,16));
        center.setBackground(UITheme.BG);

        // Card de registro (esquerda)
        JPanel cardRegistro = UITheme.card();
        cardRegistro.setLayout(new BoxLayout(cardRegistro, BoxLayout.Y_AXIS));
        cardRegistro.setPreferredSize(new Dimension(360, 0));

        cardRegistro.add(UITheme.h2("Registrar reserva"));
        cardRegistro.add(Box.createVerticalStrut(10));

        cbUsuario.setFont(UITheme.BODY);
        cbItem.setFont(UITheme.BODY);

        cardRegistro.add(field("Usuário", cbUsuario));
        cardRegistro.add(field("Item", cbItem));

        cardRegistro.add(Box.createVerticalStrut(10));
        btnReservar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btnCancelar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        cardRegistro.add(btnReservar);
        cardRegistro.add(Box.createVerticalStrut(8));
        cardRegistro.add(btnCancelar);

        // Card da tabela (direita)
        JPanel cardTabela = UITheme.card();
        cardTabela.setLayout(new BorderLayout(10,10));
        cardTabela.add(UITheme.h2("Reservas cadastradas"), BorderLayout.NORTH);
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

        cbItem.removeAllItems();
        for (Item i : RepositorioMemoria.getInstance().getItens()) cbItem.addItem(i);

        model.setRowCount(0);
        for (Reserva r : RepositorioMemoria.getInstance().getReservas()) {
            model.addRow(new Object[]{
                    r.getReservaId(),
                    r.getUsuario().getNome(),
                    r.getItem().getTitulo(),
                    r.getDataReserva(),
                    r.getStatus()
            });
        }
    }

    private void reservar() {
        try {
            Usuario u = (Usuario) cbUsuario.getSelectedItem();
            Item it = (Item) cbItem.getSelectedItem();

            if (u == null || it == null) {
                JOptionPane.showMessageDialog(this, "Selecione usuário e item.");
                return;
            }

            RepositorioMemoria.getInstance().registrarReserva(u, it);
            JOptionPane.showMessageDialog(this, "Reserva registrada!");
            refreshTudo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void cancelarSelecionada() {
        try {
            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Selecione uma reserva na tabela.");
                return;
            }

            int id = (Integer) model.getValueAt(row, 0);

            Reserva alvo = null;
            for (Reserva r : RepositorioMemoria.getInstance().getReservas()) {
                if (r.getReservaId() == id) { alvo = r; break; }
            }
            if (alvo == null) return;

            RepositorioMemoria.getInstance().cancelarReserva(alvo);
            JOptionPane.showMessageDialog(this, "Reserva cancelada!");
            refreshTudo();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
