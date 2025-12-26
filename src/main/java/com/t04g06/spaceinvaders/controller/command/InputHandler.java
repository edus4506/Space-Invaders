package com.t04g06.spaceinvaders.controller.command;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.util.HashMap;
import java.util.Map;

public class InputHandler {

    private final Map<KeyType, Command> keyCommands = new HashMap<>();
    private final Map<Character, Command> charCommands = new HashMap<>();

    public void bind(KeyType key, Command command) {
        keyCommands.put(key, command);
    }

    public void bind(char key, Command command) {
        charCommands.put(key, command);
    }

    public Command handle(KeyStroke key) {
        if (key.getKeyType() == KeyType.Character)
            return charCommands.get(key.getCharacter());

        return keyCommands.get(key.getKeyType());
    }
}
