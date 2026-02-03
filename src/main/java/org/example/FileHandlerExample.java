package org.example;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FileHandlerExample {
    private static final Logger loger = Logger.getLogger(FileHandlerExample.class.getName());
    public static void main(String[] args) throws IOException {
        FileHandler handler= new FileHandler("myLog.log");
        loger.addHandler(handler);
        loger.info("Faylga kod yoziladi");
    }
}
