package com.duoc.command;

import java.util.ArrayList;
import java.util.List;

public class Invoker {

    private final List<Command> comandos = new ArrayList<>();

    public void addCommand(Command comando) {
        comandos.add(comando);
    }

    public void ejecutarComandos() {
        for (Command c : comandos) {
            c.ejecutar();
        }
        comandos.clear(); // Limpia la cola después de ejecutarlos
    }
}
