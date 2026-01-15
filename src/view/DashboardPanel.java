package view;

import data.RepositorioMemoria;
import ui.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardPanel extends JPanel {

    // valores dos cards
    private final JLabel lblItens = new JLabel("0");
    private final JLabel lblEmprestimos = new JLabel("0");
    private final JLabel lblReservas = new JLabel("0");
    private final JLabel lblMultas = new JLabel("R$ 0");

    // tabela
    private final DefaultTableModel model =
            new DefaultTableModel(new Object[]{"Tipo", "Item", "Usuário", "Data"}, 0);
    private final JTable table = new JTable(model);

    public DashboardPanel() {
        setLayout(new BorderLayout());
        setBackground(UITheme.BG);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(criarCards(), BorderLayout.NORTH);
        add(criarTabela(), BorderLayout.CENTER);

        atualizarDados();
    }

    // ===== CARDS SUPERIORES =====
    private JComponent criarCards() {
        JPanel grid = new JPanel(new GridLayout(1, 4, 16, 16));
        grid.setBackground(UITheme.BG);

        grid.add(card("Itens disponíveis", lblItens, UITheme.ICON_BLUE, "\uD83D\uDCD6"));
        grid.add(card("Empréstimos ativos", lblEmprestimos, UITheme.ICON_GREEN, "\uD83D\uDCC4"));
        grid.add(card("Reservas", lblReservas, UITheme.ICON_YELLOW, "\uD83D\uDCC5"));
        grid.add(card("Multas pendentes", lblMultas, UITheme.ICON_RED, "$"));

        return grid;
    }

    private JPanel card(String titulo, JLabel valor, Color corIcone, String iconeTexto) {
        JPanel card = UITheme.card();
        card.setLayout(new BorderLayout());

        JPanel texto = new JPanel();
        texto.setBackground(UITheme.CARD);
        texto.setLayout(new BoxLayout(texto, BoxLayout.Y_AXIS));

        JLabel t = new JLabel(titulo);
        t.setFont(UITheme.LABEL);
        t.setForeground(UITheme.MUTED);

        valor.setFont(UITheme.BIG_NUMBER);
        valor.setForeground(UITheme.TEXT);

        texto.add(t);
        texto.add(Box.createVerticalStrut(8));
        texto.add(valor);

        JPanel icone = new JPanel(new GridBagLayout());
        icone.setBackground(corIcone);
        icone.setPreferredSize(new Dimension(44, 44));

        JLabel i = new JLabel(iconeTexto);
        i.setForeground(Color.WHITE);
        i.setFont(new Font("SansSerif", Font.BOLD, 18));
        icone.add(i);

        JPanel direita = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        direita.setBackground(UITheme.CARD);
        direita.add(icone);

        card.add(texto, BorderLayout.CENTER);
        card.add(direita, BorderLayout.EAST);

        return card;
    }

    // ===== TABELA =====
    private JComponent criarTabela() {
        JPanel cardTabela = UITheme.card();
        cardTabela.setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Últimas movimentações");
        titulo.setFont(UITheme.H2);
        cardTabela.add(titulo, BorderLayout.NORTH);

        UITheme.styleTable(table);
        cardTabela.add(new JScrollPane(table), BorderLayout.CENTER);

        return cardTabela;
    }

    // ===== ATUALIZAÇÃO DOS DADOS (simulado) =====
    private void atualizarDados() {
        RepositorioMemoria repo = RepositorioMemoria.getInstance();

        // métricas simuladas
        lblItens.setText(String.valueOf(
                repo.getItens().stream().mapToInt(i -> i.getQuantidade()).sum()
        ));
        lblEmprestimos.setText(String.valueOf(repo.getEmprestimos().size()));
        lblReservas.setText(String.valueOf(repo.getReservas().size()));
        lblMultas.setText("R$ " + repo.getMultas().size() * 10);

        // tabela (simulada a partir dos logs)
        model.setRowCount(0);
        repo.getLogs().stream().limit(6).forEach(log ->
                model.addRow(new Object[]{
                        log.getAcao(),
                        log.getTabelaAfetada(),
                        log.getUsuarioId(),
                        log.getData()
                })
        );
    }
}
