package controller;

import model.*;
import model.race.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import view.CharacterView;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Random;

public class CharacterController {

    private final CharacterView view;
    private final CharacterCaretaker caretaker = new CharacterCaretaker();
    private final ArrayList<GameCharacter> characters = new ArrayList<>();
    private final Random rnd = new Random();

    public CharacterController(CharacterView view) {
        this.view = view;
        init();
    }

    private void init() {
        view.generateBtn.addActionListener(e -> generate());
        view.undoBtn.addActionListener(e -> undo());
        view.saveBtn.addActionListener(e -> saveJson());
    }

    private void generate() {
        String name = view.nameField.getText();
        String clazz = (String) view.classBox.getSelectedItem();

        RaceInterface race = view.raceBox.getSelectedItem().equals("Gnome")
                ? new GnomeRace()
                : new HalfOrcRace();

        Stats stats = new Stats(
                rnd.nextInt(10)+1,
                rnd.nextInt(10)+1,
                race.getBonuses().strengthBonus,
                race.getBonuses().constitutionBonus
        );

        caretaker.save(new CharacterMemento(stats));

        GameCharacter character = new GameCharacter(name, clazz, race, stats);
        characters.add(character);
        view.listModel.addElement(character.toString());
    }

    private void undo() {
        CharacterMemento m = caretaker.restore();
        if (m != null && !characters.isEmpty()) {
            characters.get(characters.size()-1).setStats(m.getSavedStats());
        }
    }

    private void saveJson() {
        JSONArray arr = new JSONArray();
        for (GameCharacter c : characters) {
            JSONObject o = new JSONObject();
            o.put("name", c.getName());
            o.put("race", c.getRace().getName());
            o.put("class", c.getClazz());
            arr.add(o);
        }

        try (FileWriter fw = new FileWriter("characters.json")) {
            fw.write(arr.toJSONString());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
