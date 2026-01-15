package view;

import data.RepositorioMemoria;
import model.Log;
import ui.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LogsPanel extends JPanel {

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Data", "Ação", "Tabela", "Usuário", "Detalhes"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);

    private final JButton btnAtualizar = UITheme.primaryButton("Atualizar");

    public LogsPanel() {
        setLayout(new BorderLayout(16,16));
        setBackground(UITheme.BG);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(criarTopo(), BorderLayout.NORTH);
        add(criarCentro(), BorderLayout.CENTER);

        btnAtualizar.addActionListener(e -> carregar());
        UITheme.styleTable(table);

        carregar();
    }

    private JComponent criarTopo() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UITheme.BG);
        top.add(UITheme.h1("Logs"), BorderLayout.WEST);
        return top;
    }

    private JComponent criarCentro() {
        JPanel card = UITheme.card();
        card.setLayout(new BorderLayout(10,10));

        card.add(UITheme.h2("Registro de ações do sistema"), BorderLayout.NORTH);
        card.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(UITheme.CARD);
        btnAtualizar.setPreferredSize(new Dimension(140, 42));
        bottom.add(btnAtualizar);
        card.add(bottom, BorderLayout.SOUTH);

        return card;
    }

    private void carregar() {
        model.setRowCount(0);
        for (Log l : RepositorioMemoria.getInstance().getLogs()) {
            model.addRow(new Object[]{
                    l.getData(),
                    l.getAcao(),
                    l.getTabelaAfetada(),
                    l.getUsuarioId(),
                    "ID Reg: " + l.getIdRegistro() + " | Ant: " + l.getDadosAnteriores() + " | Novo: " + l.getNovosDados()

            });
        }
    }
}
