package org.example;

import java.io.IOException;
import java.util.logging.*;

public class LogginExample4 {
    public static void main(String[] args) throws IOException {
        Logger logger = Logger.getLogger(LogginExample4.class.getName());
        logger.setLevel(Level.ALL);

        //FileHandler yaratish va filter qo'shish
        FileHandler fileHandler = new FileHandler("logginExample4.java");
        fileHandler.setFilter(new Filter() {


            @Override
            public boolean isLoggable(LogRecord record) {
                return record.getLevel().intValue() == Level.WARNING.intValue();
            }
        });
        logger.addHandler(fileHandler);

        //Test loglari
        logger.info("Bu info Xabar");
        logger.warning("Bu warning Xabar");
        logger.severe("Bu severe Xabar");

    }
}
