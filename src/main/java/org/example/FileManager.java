package org.example;

import javax.swing.*;
import java.io.File;
import java.nio.file.Files;

public class FileManager {

    public static File chooseFile(String title) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(title);
        return chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile() : null;
    }

    public static File saveFile(String title) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(title);
        return chooser.showSaveDialog(null) == JFileChooser.APPROVE_OPTION
                ? chooser.getSelectedFile() : null;
    }

    public static byte[] readFile(File file) throws Exception {
        return Files.readAllBytes(file.toPath());
    }

    public static void writeFile(File file, byte[] data) throws Exception {
        Files.write(file.toPath(), data);
    }
}