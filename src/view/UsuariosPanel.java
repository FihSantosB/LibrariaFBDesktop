package view;

import dao.UsuarioDAO;
import model.Usuario;
import ui.UITheme;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;

public class UsuariosPanel extends JPanel {

    private final JTextField txtNome = UITheme.textField(18);
    private final JTextField txtCpf = UITheme.textField(14);
    private final JTextField txtEmail = UITheme.textField(18);
    private final JTextField txtTelefone = UITheme.textField(14);
    private final JPasswordField txtSenha = UITheme.passwordField(14);
    private final JComboBox<String> cbTipo = new JComboBox<>(new String[]{"CLIENTE", "BIBLIOTECARIO", "ADMIN"});
    private final JButton btnCadastrar = UITheme.primaryButton("Cadastrar");

    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Email", "Tipo", "Status"}, 0
    ) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public UsuariosPanel() {
        setLayout(new BorderLayout(16,16));
        setBackground(UITheme.BG);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(criarTopo(), BorderLayout.NORTH);
        add(criarCentro(), BorderLayout.CENTER);
        add(criarLateralCadastro(), BorderLayout.EAST);

        btnCadastrar.addActionListener(e -> cadastrar());
        UITheme.styleTable(table);

        carregarTabela();
    }

    private JComponent criarTopo() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(UITheme.BG);
        top.add(UITheme.h1("Usuários"), BorderLayout.WEST);
        return top;
    }

    private JComponent criarCentro() {
        JPanel center = new JPanel(new BorderLayout(12,12));
        center.setBackground(UITheme.BG);

        JPanel cardTabela = UITheme.card();
        cardTabela.setLayout(new BorderLayout(10,10));
        cardTabela.add(UITheme.h2("Lista de usuários"), BorderLayout.NORTH);
        cardTabela.add(new JScrollPane(table), BorderLayout.CENTER);

        center.add(cardTabela, BorderLayout.CENTER);
        return center;
    }

    private JComponent criarLateralCadastro() {
        JPanel side = UITheme.card();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setPreferredSize(new Dimension(320, 0));

        side.add(UITheme.h2("Cadastrar usuário"));
        side.add(Box.createVerticalStrut(10));

        side.add(field("Nome", txtNome));
        side.add(field("CPF", txtCpf));
        side.add(field("Email", txtEmail));
        side.add(field("Telefone", txtTelefone));
        side.add(field("Senha", txtSenha));

        cbTipo.setFont(UITheme.BODY);
        side.add(field("Tipo", cbTipo));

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

    private void cadastrar() {
        try {
            String nome = txtNome.getText().trim();
            String cpf = txtCpf.getText().trim();
            String email = txtEmail.getText().trim();
            String tel = txtTelefone.getText().trim();
            String senha = new String(txtSenha.getPassword());
            String tipo = (String) cbTipo.getSelectedItem();

            if (nome.isEmpty() || email.isEmpty() || senha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha ao menos Nome, Email e Senha.");
                return;
            }

            Usuario u = new Usuario(
                    0,
                    nome,
                    cpf.isEmpty() ? null : cpf,
                    email,
                    tel.isEmpty() ? null : tel,
                    senha,
                    tipo,
                    "ativo",
                    LocalDateTime.now()
            );

            usuarioDAO.inserir(u);

            JOptionPane.showMessageDialog(this, "Usuário cadastrado no banco! (ID: " + u.getUsuarioId() + ")");

            txtNome.setText("");
            txtCpf.setText("");
            txtEmail.setText("");
            txtTelefone.setText("");
            txtSenha.setText("");

            carregarTabela();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void carregarTabela() {
        model.setRowCount(0);
        for (Usuario u : usuarioDAO.listar()) {
            model.addRow(new Object[]{
                    u.getUsuarioId(),
                    u.getNome(),
                    u.getEmail(),
                    u.getTipoUsuario(),
                    u.getStatus()
            });
        }
    }
}
