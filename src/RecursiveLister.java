import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {

    private JTextArea textArea;
    private JButton startButton;
    private JButton quitButton;

    public RecursiveLister() {
        setTitle("Recursive File Lister");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== UI =====
        JLabel title = new JLabel("Recursive Directory File Lister", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));

        textArea = new JTextArea();
        textArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(textArea);

        startButton = new JButton("Start (Choose Folder)");
        quitButton = new JButton("Quit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // ===== Actions =====
        startButton.addActionListener(e -> chooseDirectory());
        quitButton.addActionListener(e -> System.exit(0));
    }

    private void chooseDirectory() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File dir = chooser.getSelectedFile();
            textArea.setText(""); // clear previous output

            textArea.append("Scanning: " + dir.getAbsolutePath() + "\n\n");

            listFilesRecursive(dir, 0);
        }
    }

    // ===== RECURSIVE METHOD =====
    private void listFilesRecursive(File file, int depth) {
        if (file == null || !file.exists()) return;

        String indent = "  ".repeat(depth);

        if (file.isFile()) {
            textArea.append(indent + "FILE: " + file.getName() + "\n");
        } else if (file.isDirectory()) {
            textArea.append(indent + "DIR: " + file.getName() + "\n");

            File[] files = file.listFiles();
            if (files != null) {
                for (File f : files) {
                    listFilesRecursive(f, depth + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RecursiveLister().setVisible(true);
        });
    }
}
