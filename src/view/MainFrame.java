package view;

import data.RepositorioMemoria;
import ui.UITheme;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    // nomes dos cards (telas)
    private static final String DASHBOARD = "DASHBOARD";
    private static final String ITENS = "ITENS";
    private static final String EMPRESTIMOS = "EMPRESTIMOS";
    private static final String RESERVAS = "RESERVAS";
    private static final String USUARIOS = "USUARIOS";
    private static final String MULTAS = "MULTAS";
    private static final String CONFIG = "CONFIG";
    private static final String LOGS = "LOGS";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel content = new JPanel(cardLayout);

    public MainFrame() {
        super("Libraria FB Desktop");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);

        UITheme.styleFrame(this);

        setLayout(new BorderLayout());

        add(criarMenuLateral(), BorderLayout.WEST);
        add(criarHeader(), BorderLayout.NORTH);
        add(criarConteudo(), BorderLayout.CENTER);
    }

    // ===== MENU LATERAL =====
    private JComponent criarMenuLateral() {
        JPanel menu = new JPanel();
        menu.setBackground(UITheme.NAVY);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setPreferredSize(new Dimension(240, 0));

        JLabel logo = new JLabel(" Libraria FB");
        logo.setForeground(Color.WHITE);
        logo.setFont(UITheme.H2);
        logo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        menu.add(logo);

        menu.add(btnSide("Dashboard", DASHBOARD));
        menu.add(btnSide("Consultar Itens", ITENS));
        menu.add(btnSide("Empréstimos", EMPRESTIMOS));
        menu.add(btnSide("Reservas", RESERVAS));
        menu.add(btnSide("Usuários", USUARIOS));
        menu.add(btnSide("Multas", MULTAS));
        menu.add(btnSide("Configurações", CONFIG));
        menu.add(btnSide("Logs", LOGS));

        menu.add(Box.createVerticalGlue());

        return menu;
    }

    private JButton btnSide(String text, String card) {
        JButton b = UITheme.sidebarButton(text);
        b.addActionListener(e -> cardLayout.show(content, card));
        return b;
    }

    // ===== HEADER SUPERIOR =====
    private JComponent criarHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setPreferredSize(new Dimension(0, 60));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER));

        JLabel titulo = new JLabel("Dashboard");
        titulo.setFont(UITheme.H1);
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        String nome = RepositorioMemoria.getInstance().getUsuarioLogado() != null
                ? RepositorioMemoria.getInstance().getUsuarioLogado().getNome()
                : "Usuário";

        JLabel ola = new JLabel("Olá, " + nome);
        ola.setFont(UITheme.BODY);
        ola.setForeground(UITheme.MUTED);

        JButton sair = new JButton("Sair");
        sair.setFont(UITheme.BODY);
        sair.setBorderPainted(false);
        sair.setContentAreaFilled(false);
        sair.setForeground(new Color(0x2563EB));
        sair.addActionListener(e -> {
            RepositorioMemoria.getInstance().logout();
            new LoginFrame().setVisible(true);
            dispose();
        });

        JPanel direita = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 18));
        direita.setBackground(Color.WHITE);
        direita.add(ola);
        direita.add(sair);

        header.add(titulo, BorderLayout.WEST);
        header.add(direita, BorderLayout.EAST);

        return header;
    }

    // ===== CONTEÚDO CENTRAL =====
    private JComponent criarConteudo() {
        content.setBackground(UITheme.BG);

        content.add(new DashboardPanel(), DASHBOARD);
        content.add(new ItensPanel(), ITENS);
        content.add(new EmprestimosPanel(), EMPRESTIMOS);
        content.add(new ReservasPanel(), RESERVAS);
        content.add(new UsuariosPanel(), USUARIOS);
        content.add(new MultasPanel(), MULTAS);
        content.add(new ConfigPanel(), CONFIG);
        content.add(new LogsPanel(), LOGS);

        return content;
    }
}
