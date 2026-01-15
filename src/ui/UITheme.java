package ui;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class UITheme {

    // ===== CORES BASE =====
    public static final Color NAVY = new Color(0x1E3A5F);      // sidebar
    public static final Color NAVY_HOVER = new Color(0x2C5282);
    public static final Color PRIMARY = new Color(0x2563EB);   // botões principais
    public static final Color BG = new Color(0xEEF3F9);        // fundo geral
    public static final Color CARD = Color.WHITE;
    public static final Color BORDER = new Color(0xDCE3ED);
    public static final Color TEXT = new Color(0x1F2937);
    public static final Color MUTED = new Color(0x6B7280);

    // ícones dos cards
    public static final Color ICON_BLUE = new Color(0x2563EB);
    public static final Color ICON_GREEN = new Color(0x22C55E);
    public static final Color ICON_YELLOW = new Color(0xF59E0B);
    public static final Color ICON_RED = new Color(0xEF4444);

    // ===== FONTES =====
    public static final Font H1 = new Font("SansSerif", Font.BOLD, 20);
    public static final Font H2 = new Font("SansSerif", Font.BOLD, 16);
    public static final Font LABEL = new Font("SansSerif", Font.PLAIN, 12);
    public static final Font BODY = new Font("SansSerif", Font.PLAIN, 13);
    public static final Font BIG_NUMBER = new Font("SansSerif", Font.BOLD, 24);

    // ===== FRAME =====
    public static void styleFrame(JFrame f) {
        f.getContentPane().setBackground(BG);
    }

    // ===== BOTÕES =====
    public static JButton primaryButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(PRIMARY);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));
        b.setFont(BODY);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JButton sidebarButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(NAVY);
        b.setForeground(new Color(0xE5E7EB));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 10));
        b.setFont(BODY);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                b.setBackground(NAVY_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                b.setBackground(NAVY);
            }
        });
        return b;
    }

    // ===== CAMPOS =====
    public static JTextField textField(int columns) {
        JTextField t = new JTextField(columns);
        t.setFont(BODY);
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        return t;
    }

    public static JPasswordField passwordField(int columns) {
        JPasswordField p = new JPasswordField(columns);
        p.setFont(BODY);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));
        return p;
    }

    // ===== CARDS =====
    public static JPanel card() {
        JPanel p = new JPanel();
        p.setBackground(CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));
        return p;
    }

    // ===== TABELAS =====
    public static void styleTable(JTable table) {
        table.setFont(BODY);
        table.setRowHeight(32);
        table.setShowVerticalLines(false);
        table.setGridColor(BORDER);

        JTableHeader h = table.getTableHeader();
        h.setFont(BODY);
        h.setBackground(new Color(0xF8FAFC));
        h.setForeground(TEXT);
        h.setBorder(BorderFactory.createLineBorder(BORDER));
    }

    // ===== LABELS =====
    public static JLabel h1(String text) {
        JLabel l = new JLabel(text);
        l.setFont(H1);
        l.setForeground(TEXT);
        return l;
    }

    public static JLabel h2(String text) {
        JLabel l = new JLabel(text);
        l.setFont(H2);
        l.setForeground(TEXT);
        return l;
    }
    public static JButton primaryWideButton(String text) {
    JButton b = primaryButton(text);
    b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
    b.setPreferredSize(new Dimension(320, 44)); // largura boa pro card do login
    return b;
    }
}
