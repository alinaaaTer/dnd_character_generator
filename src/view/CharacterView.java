package view;

import javax.swing.*;
import java.awt.*;

public class CharacterView extends JFrame {

    public JTextField nameField = new JTextField(10);
    public JComboBox<String> raceBox = new JComboBox<>(new String[]{"Gnome", "Half-Orc"});
    public JComboBox<String> classBox = new JComboBox<>(new String[]{"Warrior", "Mage"});
    public JButton generateBtn = new JButton("Generate");
    public JButton undoBtn = new JButton("Undo");
    public JButton saveBtn = new JButton("Save to JSON");

    public DefaultListModel<String> listModel = new DefaultListModel<>();
    public JList<String> characterList = new JList<>(listModel);

    public CharacterView() {
        setTitle("DnD Character Generator");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6,2));
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Race:"));
        panel.add(raceBox);
        panel.add(new JLabel("Class:"));
        panel.add(classBox);
        panel.add(generateBtn);
        panel.add(undoBtn);
        panel.add(saveBtn);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(characterList), BorderLayout.CENTER);
    }
}
