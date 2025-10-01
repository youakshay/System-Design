package org.example.Service;

import org.example.Entity.Log;

public class ConsoleOutputStrategy implements OutputStrategy{
    public static ConsoleOutputStrategy instance;

    private ConsoleOutputStrategy() {

    }

    public static ConsoleOutputStrategy getInstance() {
        if(instance == null) {
            synchronized (ConsoleOutputStrategy.class){
                if(instance == null) {
                    instance = new ConsoleOutputStrategy();
                }
            }
        }
        return instance;
    }

    @Override
    public void sendLog(Log log) {
        System.out.print(log.getLogLevel());
        System.out.print(log.getTimestamp());
        System.out.print(log.getMessage());
        System.out.println();
    }
}
