package com.duoc.command;

import java.util.ArrayList;
import java.util.List;

public class Invoker {
    private final List<Command> history = new ArrayList<>();

    public void addCommand(Command c) {
        history.add(c);
        c.ejecutar();
    }

    public void reset() {
        history.clear();
    }
}
