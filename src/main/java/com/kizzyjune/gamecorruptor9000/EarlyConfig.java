package com.kizzyjune.gamecorruptor9000;

import net.minecraft.CrashReport;
import net.minecraft.ReportedException;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class EarlyConfig {
    private static final Properties props = new Properties();
    private static final Path PROPS_PATH = Path.of("gameecorruptor9000.propeties");
    private static final String[] properties = {"skipClientBootstrap","corruptText"};
    // Used for storing settings for corruptions that must be queried before Neo's config is available

    public static void write(String property, String content) {
        int index = 0;
        boolean isValidProperty = false;
        while (index != properties.length) {
            if (property.equals(properties[index])) {
                isValidProperty = true;
                break;
            }
            index++;
        }
        if (isValidProperty) {
            props.setProperty(property,content);
            return;
        }
        IllegalArgumentException iae = new IllegalArgumentException("(GameCorruptor9000) tried to write property " + property + ", this property doesn't exist");
        CrashReport cr = CrashReport.forThrowable(iae,iae.getMessage());
        throw new ReportedException(cr);
    }

    public static String read(String property) {
        int index = 0;
        boolean isValidProperty = false;
        while (index != properties.length) {
            if (property.equals(properties[index])) {
                isValidProperty = true;
                break;
            }
            index++;
        }
        if (isValidProperty) {
            return props.get(property) == null ? "invalid" : props.get(property).toString();
        }
        IllegalArgumentException iae = new IllegalArgumentException("(GameCorruptor9000) tried to read property " + property + ", this property doesn't exist");
        CrashReport cr = CrashReport.forThrowable(iae,iae.getMessage());
        throw new ReportedException(cr);
    }

    public static void save() {
        try {
            props.store(new FileWriter(PROPS_PATH.toString()), "GameCorruptor9000 config file used for\ngetting options that must be loaded early before the game finished loading to work properly");
        } catch (IOException e) {
            CrashReport cr = CrashReport.forThrowable(e, e.getMessage());
            throw new ReportedException(cr);
        }
    }

    public static void load() {
        checkIfPropsFileExists();
        try {
            props.load(new FileReader(PROPS_PATH.toFile()));
            int index = 0;
            if (props.isEmpty()) {
                while (index != properties.length) {
                    props.setProperty(properties[index],"false");
                    index++;
                }
            }
        } catch (IOException e) {
            CrashReport cr = CrashReport.forThrowable(e, e.getMessage());
            throw new ReportedException(cr);
        }
    }
    private static void checkIfPropsFileExists() {
        try {
            if (!Files.exists(PROPS_PATH)) Files.createFile(PROPS_PATH);
        } catch (IOException e) {
            CrashReport cr = CrashReport.forThrowable(e,e.getMessage());
            throw new ReportedException(cr);
        }
    }
}
