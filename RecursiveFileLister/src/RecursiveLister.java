import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea outputArea;
    private JButton startButton;
    private JButton quitButton;

    public RecursiveLister() {
        setTitle("Recursive Directory Lister");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Title
        JLabel titleLabel = new JLabel("Recursive Directory Lister", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));

        // Text Area with Scroll Pane
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);

        // Buttons
        startButton = new JButton("Select Directory");
        quitButton = new JButton("Quit");

        startButton.addActionListener(e -> chooseDirectory());
        quitButton.addActionListener(e -> System.exit(0));

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        // Layout
        setLayout(new BorderLayout(10, 10));
        add(titleLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void chooseDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDir = chooser.getSelectedFile();
            outputArea.setText(""); // Clear previous results
            listFilesRecursive(selectedDir);
        }
    }

    // Recursive method
    private void listFilesRecursive(File file) {
        if (file.isFile()) {
            outputArea.append(file.getAbsolutePath() + "\n");
        } else if (file.isDirectory()) {
            outputArea.append("\n[" + file.getAbsolutePath() + "]\n");
            File[] files = file.listFiles();
            if (files != null) {
                for (File f : files) {
                    listFilesRecursive(f);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RecursiveLister app = new RecursiveLister();
            app.setVisible(true);
        });
    }
}
