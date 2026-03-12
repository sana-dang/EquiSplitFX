package com.equisplit;

import javafx.application.Application;

/**
 * MainApp — Entry point required by the JavaFX Maven plugin.
 * Delegates to EquiSplitApp which is the real Application class.
 */
public class MainApp {
    public static void main(String[] args) {
        Application.launch(EquiSplitApp.class, args);
    }
}
