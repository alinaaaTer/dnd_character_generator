package model;

import java.util.Stack;

public class CharacterCaretaker {
    private final Stack<CharacterMemento> history = new Stack<>();

    public void save(CharacterMemento memento) {
        history.push(memento);
    }

    public CharacterMemento restore() {
        return history.isEmpty() ? null : history.pop();
    }
}
