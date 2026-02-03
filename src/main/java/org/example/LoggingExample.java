package org.example;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggingExample {
    private static final Logger logger = Logger.getLogger(LoggingExample.class.getName());
    public static void main(String[] args) {
        logger.info("DASTUR ISHGA TUSHDI");
        logger.log(Level.INFO, "Hello World");
        logger.setLevel(Level.INFO);
        logger.severe("Severe World");
        logger.warning("Warning World");
        logger.fine("Fine World");

    }
}
