package app;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Dashboard extends JFrame {
    private final JTextArea output = new JTextArea();

    private static final Color BACKGROUND = new Color(246, 247, 249);
    private static final Color INK = new Color(34, 40, 49);
    private static final Color MUTED = new Color(105, 113, 122);
    private static final Color ACCENT = new Color(40, 91, 145);

    public Dashboard() {
        super("Activité pratique — Java OOP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 650));
        setSize(1080, 760);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BACKGROUND);
        setLayout(new BorderLayout(18, 18));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        showWelcome();
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(24, 28, 22, 28));

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Java OOP — Activité pratique");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(INK);

        JLabel subtitle = new JLabel("Six exercices · Héritage · Abstraction · Interfaces · Polymorphisme");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        titles.add(title);
        titles.add(Box.createVerticalStrut(7));
        titles.add(subtitle);
        header.add(titles, BorderLayout.WEST);
        return header;
    }

    private JComponent createMainContent() {
        JPanel main = new JPanel(new BorderLayout(18, 18));
        main.setOpaque(false);
        main.setBorder(new EmptyBorder(0, 24, 0, 24));

        JPanel left = new JPanel(new BorderLayout(0, 12));
        left.setOpaque(false);
        JLabel section = new JLabel("EXERCICES");
        section.setFont(new Font("SansSerif", Font.BOLD, 12));
        section.setForeground(MUTED);
        left.add(section, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(0, 2, 12, 12));
        cards.setOpaque(false);
        cards.add(createExerciseCard("01", "Bibliothèque", "Héritage et composition", "exercice1"));
        cards.add(createExerciseCard("03", "Véhicules", "Héritage et redéfinition", "exercice3"));
        cards.add(createExerciseCard("04", "Employés", "Classe abstraite", "exercice4"));
        cards.add(createExerciseCard("05", "Figures géométriques", "Abstraction et calculs", "exercice5"));
        cards.add(createExerciseCard("06", "Emprunt", "Implémentation d'interface", "exercice6"));
        cards.add(createExerciseCard("07", "Paiement", "Polymorphisme", "exercice7"));
        left.add(cards, BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout(0, 10));
        right.setOpaque(false);
        JPanel outputHeader = new JPanel(new BorderLayout());
        outputHeader.setOpaque(false);
        JLabel outputTitle = new JLabel("SORTIE");
        outputTitle.setFont(new Font("SansSerif", Font.BOLD, 12));
        outputTitle.setForeground(MUTED);
        JButton clear = new JButton("Effacer");
        clear.setFocusable(false);
        clear.addActionListener(e -> output.setText(""));
        outputHeader.add(outputTitle, BorderLayout.WEST);
        outputHeader.add(clear, BorderLayout.EAST);

        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        output.setForeground(new Color(225, 230, 235));
        output.setBackground(new Color(28, 32, 38));
        output.setBorder(new EmptyBorder(16, 16, 16, 16));
        output.setLineWrap(true);
        output.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 224, 229)));
        right.add(outputHeader, BorderLayout.NORTH);
        right.add(scroll, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setResizeWeight(0.53);
        split.setBorder(null);
        split.setOpaque(false);
        split.setDividerSize(10);
        main.add(split, BorderLayout.CENTER);
        return main;
    }

    private JPanel createExerciseCard(String number, String title, String description, String exercise) {
        JPanel card = new JPanel(new BorderLayout(0, 9));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 228, 232)),
                new EmptyBorder(16, 16, 16, 16)));

        JLabel numberLabel = new JLabel("EXERCICE " + number);
        numberLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        numberLabel.setForeground(ACCENT);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setForeground(INK);

        JLabel descLabel = new JLabel(description);
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        descLabel.setForeground(MUTED);

        JPanel text = new JPanel();
        text.setOpaque(false);
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.add(numberLabel);
        text.add(Box.createVerticalStrut(8));
        text.add(titleLabel);
        text.add(Box.createVerticalStrut(4));
        text.add(descLabel);

        JButton run = new JButton("Exécuter");
        run.setBackground(ACCENT);
        run.setForeground(Color.WHITE);
        run.setFocusPainted(false);
        run.setBorder(new EmptyBorder(8, 13, 8, 13));
        run.addActionListener(e -> ExerciseRunner.run(exercise, output));

        card.add(text, BorderLayout.CENTER);
        card.add(run, BorderLayout.SOUTH);
        return card;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(BACKGROUND);
        footer.setBorder(new EmptyBorder(0, 26, 16, 26));
        JLabel label = new JLabel("Projet pédagogique Maven · Java 25 · Interface Swing");
        label.setFont(new Font("SansSerif", Font.PLAIN, 11));
        label.setForeground(MUTED);
        footer.add(label, BorderLayout.WEST);
        return footer;
    }

    private void showWelcome() {
        output.setText("Bienvenue dans Activité pratique — Java OOP.\n\n"
                + "Sélectionnez un exercice puis cliquez sur « Exécuter ».\n"
                + "Les résultats de la démonstration apparaîtront ici.\n\n"
                + "Remarque : cette interface lance les classes de démonstration "
                + "des exercices ; elle ne remplace pas leur code métier.");
    }
}
