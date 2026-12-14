
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.Stack;

public class GameVaultGUI extends JFrame {

    private LinkedList<String> history = new LinkedList<>();
    private Stack<String> undo = new Stack<>();
    private Stack<String> redo = new Stack<>();

    private JTextField moveInput;
    private JTextField searchInput;
    private JPanel historyPanel;

    private JLabel totalMoves;
    private JLabel undoCount;
    private JLabel redoCount;
    private JLabel statusLabel;

    private final Color BG = new Color(5, 5, 5);
    private final Color PANEL = new Color(20, 20, 20);
    private final Color CARD = new Color(30, 30, 30);
    private final Color PURPLE = new Color(112, 40, 216);
    private final Color BLUE = new Color(0, 130, 220);
    private final Color TEXT = Color.WHITE;
    private final Color MUTED = new Color(170, 170, 180);
    private final Color GREEN = new Color(0, 220, 150);
    private final Color RED = new Color(220, 55, 75);

    public GameVaultGUI() {

        setTitle("GAMEVAULT - Gaming History System");
        setSize(1100, 750);
        setMinimumSize(new Dimension(900, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(25, 30, 25, 30));
        setContentPane(main);

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel heading = new JLabel("GAMEVAULT");
        heading.setFont(new Font("Arial", Font.BOLD, 34));
        heading.setForeground(PURPLE);

        JLabel subtitle = new JLabel(
            "GAME HISTORY & UNDO MANAGEMENT SYSTEM"
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(MUTED);

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        JLabel online = new JLabel("● SYSTEM ONLINE");
        online.setFont(new Font("Arial", Font.BOLD, 13));
        online.setForeground(GREEN);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(online, BorderLayout.EAST);

        main.add(header, BorderLayout.NORTH);

        // MAIN CONTENT
        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setOpaque(false);

        // LEFT ACTION PANEL
        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(PANEL);
        left.setBorder(new EmptyBorder(22, 20, 22, 20));
        left.setPreferredSize(new Dimension(290, 0));

        left.add(sectionTitle("ADD NEW MOVE"));
        left.add(Box.createVerticalStrut(15));

        moveInput = new JTextField();
        styleField(moveInput);
        left.add(moveInput);

        left.add(Box.createVerticalStrut(12));

        JButton addButton = createButton(
            "+  ADD MOVE", PURPLE
        );
        left.add(addButton);

        left.add(Box.createVerticalStrut(28));
        left.add(sectionTitle("MOVE CONTROLS"));
        left.add(Box.createVerticalStrut(15));

        JButton undoButton = createButton(
            "↶  UNDO LAST MOVE", BLUE
        );
        JButton redoButton = createButton(
            "↷  REDO LAST MOVE", BLUE
        );

        left.add(undoButton);
        left.add(Box.createVerticalStrut(12));
        left.add(redoButton);

        left.add(Box.createVerticalStrut(28));
        left.add(sectionTitle("SEARCH MOVES"));
        left.add(Box.createVerticalStrut(15));

        searchInput = new JTextField();
        styleField(searchInput);
        left.add(searchInput);

        left.add(Box.createVerticalStrut(12));

        JButton searchButton = createButton(
            "⌕  SEARCH", new Color(70, 70, 70)
        );
        left.add(searchButton);

        left.add(Box.createVerticalStrut(12));

        JButton clearButton = createButton(
            "✕  CLEAR HISTORY", RED
        );
        left.add(clearButton);

        // RIGHT HISTORY PANEL
        JPanel right = new JPanel(new BorderLayout(12, 15));
        right.setOpaque(false);

        JLabel historyHeading = sectionTitle("GAME MOVE HISTORY");
        right.add(historyHeading, BorderLayout.NORTH);

        historyPanel = new JPanel();
        historyPanel.setLayout(new BoxLayout(historyPanel, BoxLayout.Y_AXIS));
        historyPanel.setBackground(BG);
        historyPanel.setBorder(new EmptyBorder(5, 5, 5, 5));

        JScrollPane scroll = new JScrollPane(historyPanel);
        scroll.setBorder(new LineBorder(new Color(55, 55, 65)));
        scroll.getViewport().setBackground(BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        right.add(scroll, BorderLayout.CENTER);

        // STATISTICS
        JPanel stats = new JPanel(new GridLayout(1, 3, 12, 0));
        stats.setOpaque(false);

        totalMoves = new JLabel("0");
        undoCount = new JLabel("0");
        redoCount = new JLabel("0");

        stats.add(statCard("TOTAL MOVES", totalMoves, PURPLE));
        stats.add(statCard("UNDO STACK", undoCount, GREEN));
        stats.add(statCard("REDO STACK", redoCount, BLUE));

        right.add(stats, BorderLayout.SOUTH);

        content.add(left, BorderLayout.WEST);
        content.add(right, BorderLayout.CENTER);

        main.add(content, BorderLayout.CENTER);

        // FOOTER
        statusLabel = new JLabel("  Ready. Start adding your game moves.");
        statusLabel.setForeground(MUTED);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.add(statusLabel, BorderLayout.WEST);

        JLabel footerText = new JLabel("JAVA | DATA STRUCTURES PROJECT");
        footerText.setForeground(MUTED);
        footerText.setFont(new Font("Arial", Font.PLAIN, 10));

        footer.add(footerText, BorderLayout.EAST);
        main.add(footer, BorderLayout.SOUTH);

        // ACTION LISTENERS
        addButton.addActionListener(e -> addMove());
        undoButton.addActionListener(e -> undoMove());
        redoButton.addActionListener(e -> redoMove());
        searchButton.addActionListener(e -> searchMove());
        clearButton.addActionListener(e -> clearHistory());

        moveInput.addActionListener(e -> addMove());
        searchInput.addActionListener(e -> searchMove());

        updateDisplay();
    }

    private JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(TEXT);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(10, 10, 10));
        field.setForeground(TEXT);
        field.setCaretColor(PURPLE);
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(new CompoundBorder(
            new LineBorder(new Color(90, 50, 150), 1),
            new EmptyBorder(10, 12, 10, 12)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        field.setPreferredSize(new Dimension(220, 43));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(TEXT);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(13, 12, 13, 12));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        return button;
    }

    private JPanel statCard(String name, JLabel value, Color color) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(PANEL);
        card.setBorder(new CompoundBorder(
            new LineBorder(new Color(65, 65, 75), 1),
            new EmptyBorder(13, 15, 13, 15)
        ));

        JLabel label = new JLabel(name);
        label.setForeground(MUTED);
        label.setFont(new Font("Arial", Font.BOLD, 10));

        value.setForeground(color);
        value.setFont(new Font("Arial", Font.BOLD, 26));

        card.add(label);
        card.add(Box.createVerticalStrut(7));
        card.add(value);

        return card;
    }

    // ADD MOVE
    private void addMove() {

        String move = moveInput.getText().trim();

        if (move.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter a game move."
            );
            return;
        }

        history.addLast(move);
        undo.push(move);
        redo.clear();

        moveInput.setText("");

        statusLabel.setText("  Move added: " + move);
        updateDisplay();
    }

    // UNDO
    private void undoMove() {

        if (undo.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Nothing to undo!"
            );
            return;
        }

        String last = undo.pop();

        redo.push(last);
        history.removeLast();

        statusLabel.setText("  Undo completed: " + last);
        updateDisplay();
    }

    // REDO
    private void redoMove() {

        if (redo.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Nothing to redo!"
            );
            return;
        }

        String restored = redo.pop();

        undo.push(restored);
        history.addLast(restored);

        statusLabel.setText("  Redo completed: " + restored);
        updateDisplay();
    }

    // SEARCH
    private void searchMove() {

        String query = searchInput.getText().trim().toLowerCase();

        if (query.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Enter a move name to search."
            );
            return;
        }

        StringBuilder result = new StringBuilder();

        for (String move : history) {
            if (move.toLowerCase().contains(query)) {
                result.append("• ").append(move).append("\n");
            }
        }

        if (result.length() == 0) {
            JOptionPane.showMessageDialog(
                this, "No matching move found."
            );
            statusLabel.setText("  No matching move found.");
        } else {
            JOptionPane.showMessageDialog(
                this, "Matching moves:\n\n" + result
            );
            statusLabel.setText("  Search completed.");
        }
    }

    // CLEAR HISTORY
    private void clearHistory() {

        int answer = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to clear all history?",
            "Confirm Clear",
            JOptionPane.YES_NO_OPTION
        );

        if (answer == JOptionPane.YES_OPTION) {

            history.clear();
            undo.clear();
            redo.clear();

            statusLabel.setText("  All history cleared.");
            updateDisplay();
        }
    }

    // UPDATE DISPLAY
    private void updateDisplay() {

        historyPanel.removeAll();

        if (history.isEmpty()) {

            JLabel empty = new JLabel(
                "  No game moves yet. Add your first move!"
            );

            empty.setForeground(MUTED);
            empty.setFont(new Font("Arial", Font.PLAIN, 15));
            empty.setBorder(new EmptyBorder(25, 15, 25, 15));

            historyPanel.add(empty);

        } else {

            for (int i = 0; i < history.size(); i++) {

                final String move = history.get(i);

                JPanel card = new JPanel(new BorderLayout(12, 5));
                card.setBackground(CARD);
                card.setBorder(new CompoundBorder(
                    new LineBorder(new Color(90, 50, 150), 1),
                    new EmptyBorder(15, 15, 15, 15)
                ));

                card.setMaximumSize(
                    new Dimension(Integer.MAX_VALUE, 65)
                );

                JLabel number = new JLabel(
                    String.format("%02d", i + 1)
                );

                number.setFont(new Font("Arial", Font.BOLD, 18));
                number.setForeground(PURPLE);

                JLabel name = new JLabel(move);
                name.setFont(new Font("Arial", Font.BOLD, 14));
                name.setForeground(TEXT);

                JLabel status = new JLabel("● SAVED");
                status.setFont(new Font("Arial", Font.BOLD, 10));
                status.setForeground(GREEN);

                card.add(number, BorderLayout.WEST);
                card.add(name, BorderLayout.CENTER);
                card.add(status, BorderLayout.EAST);

                historyPanel.add(card);
                historyPanel.add(Box.createVerticalStrut(10));
            }
        }

        totalMoves.setText(String.valueOf(history.size()));
        undoCount.setText(String.valueOf(undo.size()));
        redoCount.setText(String.valueOf(redo.size()));

        historyPanel.revalidate();
        historyPanel.repaint();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new GameVaultGUI().setVisible(true);
        });
    }
}
