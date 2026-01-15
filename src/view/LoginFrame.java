package view;

import dao.UsuarioDAO;
import model.Usuario;
import ui.UITheme;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField txtEmail = UITheme.textField(22);
    private final JPasswordField txtSenha = UITheme.passwordField(22);
    private final JButton btnEntrar = UITheme.primaryWideButton("Entrar");
    private final JLabel lblMsg = new JLabel(" ");

    public LoginFrame() {
        setTitle("LibrariaFB - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        UITheme.styleFrame(this);
        setContentPane(criarConteudo());

        pack();
        setMinimumSize(new Dimension(560, 520)); // ✅ evita “cortado”
        setLocationRelativeTo(null);
        setResizable(false);
    }

    private JPanel criarConteudo() {
        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(UITheme.BG);

        JPanel card = UITheme.card();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        card.setPreferredSize(new Dimension(460, 420));

        JLabel titulo = UITheme.h1("Acesso ao Sistema");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(titulo);
        card.add(Box.createVerticalStrut(16));

        card.add(campo("E-mail", txtEmail));
        card.add(Box.createVerticalStrut(10));
        card.add(campo("Senha", txtSenha));
        card.add(Box.createVerticalStrut(14));

        btnEntrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEntrar.setPreferredSize(new Dimension(400, 44));
        btnEntrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        btnEntrar.addActionListener(e -> autenticar());
        txtSenha.addActionListener(e -> autenticar());

        card.add(btnEntrar);
        card.add(Box.createVerticalStrut(10));

        lblMsg.setForeground(new Color(180, 0, 0));
        lblMsg.setFont(UITheme.LABEL);
        lblMsg.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(lblMsg);

        card.add(Box.createVerticalStrut(14));
        card.add(credenciaisDeTeste()); // ✅ aqui entra a área com os logins

        root.add(card);
        return root;
    }

    private JPanel campo(String label, JComponent field) {
        JPanel p = new JPanel(new BorderLayout(6, 6));
        p.setBackground(UITheme.CARD);

        JLabel l = new JLabel(label);
        l.setFont(UITheme.LABEL);
        l.setForeground(UITheme.MUTED);

        p.add(l, BorderLayout.NORTH);
        p.add(field, BorderLayout.CENTER);
        return p;
    }

    
    private JPanel credenciaisDeTeste() {
        JPanel box = new JPanel();
        box.setBackground(UITheme.CARD);
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
            ));

        JLabel titulo = new JLabel("Credenciais de teste (dados iniciais do banco)");
        titulo.setFont(UITheme.LABEL);
        titulo.setForeground(UITheme.MUTED);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.add(titulo);
        box.add(Box.createVerticalStrut(8));

        JLabel l1 = new JLabel("Admin: admin@libraria.com | senha: admin123");
        JLabel l2 = new JLabel("Funcionário: func1@libraria.com | senha: func123");
        JLabel l3 = new JLabel("Cliente: cliente1@email.com | senha: cliente123");

        JLabel[] labels = { l1, l2, l3 };

        for (JLabel l : labels) {
            l.setFont(UITheme.BODY);
            l.setAlignmentX(Component.CENTER_ALIGNMENT); // ✅ centraliza texto
            box.add(l);
            box.add(Box.createVerticalStrut(4));
            }

        box.add(Box.createVerticalStrut(10));

    JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0)); // ✅ centralizado
    buttons.setBackground(UITheme.CARD);

      JButton bAdmin = new JButton("Usar Admin");
      JButton bFunc = new JButton("Usar Funcionário");
      JButton bCli = new JButton("Usar Cliente");

       bAdmin.setFont(UITheme.BODY);
       bFunc.setFont(UITheme.BODY);
       bCli.setFont(UITheme.BODY);

       bAdmin.addActionListener(e -> preencher("admin@libraria.com", "admin123"));
       bFunc.addActionListener(e -> preencher("func1@libraria.com", "func123"));
       bCli.addActionListener(e -> preencher("cliente1@email.com", "cliente123"));

        buttons.add(bAdmin);
        buttons.add(bFunc);
        buttons.add(bCli);

     box.add(buttons);

     return box;
    }

    private void preencher(String email, String senha) {
        txtEmail.setText(email);
        txtSenha.setText(senha);
        lblMsg.setText(" ");
        txtSenha.requestFocus();
    }

    private void autenticar() {
        lblMsg.setText(" ");

        String email = txtEmail.getText().trim();
        String senha = new String(txtSenha.getPassword()).trim();

        if (email.isEmpty() || senha.isEmpty()) {
            lblMsg.setText("Informe e-mail e senha.");
            return;
        }

        try {
            UsuarioDAO dao = new UsuarioDAO();
            Usuario u = dao.autenticar(email, senha);

            if (u == null) {
                lblMsg.setText("E-mail ou senha inválidos.");
                return;
            }

            MainFrame main = new MainFrame();
            main.setVisible(true);
            dispose();

        } catch (Exception ex) {
            lblMsg.setText("Erro: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}
