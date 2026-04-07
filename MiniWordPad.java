import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class MiniWordPad extends JFrame {

    JTextArea textArea;

    public MiniWordPad() {

        // Updated Title
        setTitle("Mini WordPad - Saanvi Dixit | Reg: 23BCE11681");

        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        textArea = new JTextArea();
        add(new JScrollPane(textArea));

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();

        // FILE MENU
        JMenu fileMenu = new JMenu("File");

        JMenuItem newFile = new JMenuItem("New");
        JMenuItem openFile = new JMenuItem("Open");
        JMenuItem saveFile = new JMenuItem("Save");

        fileMenu.add(newFile);
        fileMenu.add(openFile);
        fileMenu.add(saveFile);

        // EDIT MENU
        JMenu editMenu = new JMenu("Edit");

        JMenuItem cut = new JMenuItem("Cut");
        JMenuItem copy = new JMenuItem("Copy");
        JMenuItem paste = new JMenuItem("Paste");

        editMenu.add(cut);
        editMenu.add(copy);
        editMenu.add(paste);

        // FORMAT MENU
        JMenu formatMenu = new JMenu("Format");

        JMenuItem fontSize = new JMenuItem("Font Size");
        JMenuItem textColor = new JMenuItem("Text Color");

        formatMenu.add(fontSize);
        formatMenu.add(textColor);

        // EXTRA MENU (Dark Mode)
        JMenu extraMenu = new JMenu("Extra");
        JMenuItem darkMode = new JMenuItem("Toggle Dark Mode");

        extraMenu.add(darkMode);

        // Add all menus
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);
        menuBar.add(extraMenu);

        setJMenuBar(menuBar);

        // ================= ACTIONS =================

        // New
        newFile.addActionListener(e -> textArea.setText(""));

        // Open
        openFile.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int option = chooser.showOpenDialog(this);

            if (option == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();

                try {
                    BufferedReader reader = new BufferedReader(new FileReader(file));
                    textArea.read(reader, null);
                    reader.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error opening file");
                }
            }
        });

        // Save
        saveFile.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int option = chooser.showSaveDialog(this);

            if (option == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();

                try {
                    BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                    textArea.write(writer);
                    writer.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error saving file");
                }
            }
        });

        // Cut, Copy, Paste
        cut.addActionListener(e -> textArea.cut());
        copy.addActionListener(e -> textArea.copy());
        paste.addActionListener(e -> textArea.paste());

        // Font Size
        fontSize.addActionListener(e -> {
            String size = JOptionPane.showInputDialog("Enter Font Size:");
            try {
                int s = Integer.parseInt(size);
                textArea.setFont(new Font("Arial", Font.PLAIN, s));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid size");
            }
        });

        // Text Color
        textColor.addActionListener(e -> {
            Color color = JColorChooser.showDialog(this, "Choose Color", Color.BLACK);
            if (color != null) {
                textArea.setForeground(color);
            }
        });

        // 🌙 Dark Mode Toggle
        final boolean[] isDark = {false};

        darkMode.addActionListener(e -> {
            if (!isDark[0]) {
                textArea.setBackground(Color.BLACK);
                textArea.setForeground(Color.WHITE);
                textArea.setCaretColor(Color.WHITE);
                isDark[0] = true;
            } else {
                textArea.setBackground(Color.WHITE);
                textArea.setForeground(Color.BLACK);
                textArea.setCaretColor(Color.BLACK);
                isDark[0] = false;
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniWordPad();
    }
}
