package org.example;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class FileHandlerExample2 {
    private static final Logger logger = Logger.getLogger(FileHandlerExample2.class.getName());

    public static void main(String[] args) throws IOException {
        FileHandler handler= new FileHandler("myLog.log");
        handler.setFormatter(new SimpleFormatter());
        logger.addHandler(handler);
        logger.info("Bu oddiy formati log ");
    }
}
