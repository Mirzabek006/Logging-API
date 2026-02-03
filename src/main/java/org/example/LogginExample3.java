package org.example;

import java.util.logging.*;

public class LogginExample3  implements Filter {
    @Override
    public boolean isLoggable(LogRecord record) {
        return false;
    }
    private static final Logger logger= Logger.getLogger(LogginExample3.class.getName());

    public static void main(String[] args) {
logger.setLevel(Level.ALL);
// Filter qo'shish
        logger.setFilter(new LogginExample3());
        //Handler qo'shish
        ConsoleHandler handler = new ConsoleHandler();
        logger.addHandler(handler);
        //Test loglari
        logger.info("Bu info xabar ") ;  //Bu ko'rinmaydi
        logger.warning("Bu warning Xabar"); //Ko'rinmaydi
        logger.severe("Bu severe Xabar"); //Ko'rinadi
        System.out.println(logger);

    }

}
