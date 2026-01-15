package view;

import dao.ItemDAO;
import model.Item;
import ui.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.List;

public class ItensPanel extends JPanel {

    private final JTextField txtBusca = UITheme.textField(20);
    private final JComboBox<String> cbTipo = new JComboBox<>(new String[]{"TODOS", "LIVRO", "REVISTA", "HQ"});
    private final JComboBox<String> cbStatus = new JComboBox<>(new String[]{"TODOS", "DISPONIVEL", "INDISPONIVEL"});
    private final JButton btnBuscar = UITheme.primaryButton("Buscar");
    private final JButton btnLimpar = new JButton("Limpar");

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Título", "Autor", "Tipo", "Qtd", "Status"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);

    // cadastro
    private final JTextField txtTitulo = UITheme.textField(16);
    private final JTextField txtAutor = UITheme.textField(16);
    private final JComboBox<String> cbTipoCad = new JComboBox<>(new String[]{"LIVRO", "REVISTA", "HQ"});
    private final JSpinner spQtd = new JSpinner(new SpinnerNumberModel(1, 0, 999, 1));
    private final JButton btnCadastrar = UITheme.primaryButton("Cadastrar");

    private final ItemDAO itemDAO = new ItemDAO();

    public ItensPanel() {
        setLayout(new BorderLayout(16,16));
        setBackground(UITheme.BG);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(criarTopo(), BorderLayout.NORTH);
        add(criarCentro(), BorderLayout.CENTER);
        add(criarLateralCadastro(), BorderLayout.EAST);

        btnBuscar.addActionListener(e -> carregarTabela());
        btnLimpar.addActionListener(e -> limparFiltros());
        btnCadastrar.addActionListener(e -> cadastrarItem());

        UITheme.styleTable(table);
        carregarTabela();
    }

    private JComponent criarTopo() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UITheme.BG);
        top.add(UITheme.h1("Consulta de Itens"), BorderLayout.WEST);
        return top;
    }

    private JComponent criarCentro() {
        JPanel center = new JPanel(new BorderLayout(12,12));
        center.setBackground(UITheme.BG);

        JPanel filtros = UITheme.card();
        filtros.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx=0; c.gridy=0;
        filtros.add(new JLabel("Busca (título/autor):"), c);
        c.gridx=1;
        filtros.add(txtBusca, c);

        c.gridx=2;
        filtros.add(new JLabel("Tipo:"), c);
        c.gridx=3;
        cbTipo.setFont(UITheme.BODY);
        filtros.add(cbTipo, c);

        c.gridx=4;
        filtros.add(new JLabel("Status:"), c);
        c.gridx=5;
        cbStatus.setFont(UITheme.BODY);
        filtros.add(cbStatus, c);

        c.gridx=6;
        btnBuscar.setPreferredSize(new Dimension(110, 40));
        filtros.add(btnBuscar, c);

        c.gridx=7;
        btnLimpar.setPreferredSize(new Dimension(90, 40));
        filtros.add(btnLimpar, c);

        center.add(filtros, BorderLayout.NORTH);

        JPanel cardTabela = UITheme.card();
        cardTabela.setLayout(new BorderLayout(10,10));
        cardTabela.add(UITheme.h2("Resultados"), BorderLayout.NORTH);
        cardTabela.add(new JScrollPane(table), BorderLayout.CENTER);

        center.add(cardTabela, BorderLayout.CENTER);
        return center;
    }

    private JComponent criarLateralCadastro() {
        JPanel side = UITheme.card();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setPreferredSize(new Dimension(320, 0));

        side.add(UITheme.h2("Cadastro rápido"));
        side.add(Box.createVerticalStrut(10));

        side.add(field("Título", txtTitulo));
        side.add(field("Autor", txtAutor));

        cbTipoCad.setFont(UITheme.BODY);
        side.add(field("Tipo", cbTipoCad));

        JComponent qtd = spQtd;
        qtd.setFont(UITheme.BODY);
        side.add(field("Quantidade", qtd));

        side.add(Box.createVerticalStrut(10));
        btnCadastrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        side.add(btnCadastrar);

        side.add(Box.createVerticalGlue());
        return side;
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

    private void carregarTabela() {
        String busca = txtBusca.getText().trim().toLowerCase();
        String tipo = (String) cbTipo.getSelectedItem();
        String statusFiltro = (String) cbStatus.getSelectedItem();

        List<Item> itens = itemDAO.listar();
        model.setRowCount(0);

        for (Item i : itens) {
            boolean okBusca = busca.isEmpty()
                    || (i.getTitulo() != null && i.getTitulo().toLowerCase().contains(busca))
                    || (i.getAutor() != null && i.getAutor().toLowerCase().contains(busca));

            boolean okTipo = "TODOS".equals(tipo) || (i.getTipoItem() != null && i.getTipoItem().equalsIgnoreCase(tipo));

            String st = (i.getQuantidade() > 0) ? "DISPONIVEL" : "INDISPONIVEL";
            boolean okStatus = "TODOS".equals(statusFiltro) || st.equalsIgnoreCase(statusFiltro);

            if (okBusca && okTipo && okStatus) {
                model.addRow(new Object[]{
                        i.getItemId(),
                        i.getTitulo(),
                        i.getAutor(),
                        i.getTipoItem(),
                        i.getQuantidade(),
                        st
                });
            }
        }
    }

    private void limparFiltros() {
        txtBusca.setText("");
        cbTipo.setSelectedIndex(0);
        cbStatus.setSelectedIndex(0);
        carregarTabela();
    }

    private void cadastrarItem() {
        try {
            String titulo = txtTitulo.getText().trim();
            String autor = txtAutor.getText().trim();
            String tipo = (String) cbTipoCad.getSelectedItem();
            int qtd = (Integer) spQtd.getValue();

            if (titulo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o título.");
                return;
            }

            // Campos que não estão no form ficam como null/valor padrão
            Item novo = new Item(
                    0,
                    titulo,
                    autor.isEmpty() ? null : autor,
                    null,  // editora
                    null,  // isbn
                    null,  // genero
                    null,  // ano
                    null,  // sinopse
                    qtd,
                    null,  // localizacao
                    tipo,
                    (qtd > 0 ? "DISPONIVEL" : "INDISPONIVEL"),
                    null,  // capaUrl
                    LocalDateTime.now()
            );

            itemDAO.inserir(novo);

            txtTitulo.setText("");
            txtAutor.setText("");
            spQtd.setValue(1);

            carregarTabela();
            JOptionPane.showMessageDialog(this, "Item cadastrado no banco!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }
}
