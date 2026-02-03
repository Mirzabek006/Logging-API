package org.example;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LogginExample2 {
    private static final Logger logger = Logger.getLogger(LogginExample2.class.getName());
    public static void main(String[] args) {
        logger.log(Level.SEVERE, "SERVER ERROR");
        logger.log(Level.FINE, "METOD ISHGA TUSHDI");

    }
}
