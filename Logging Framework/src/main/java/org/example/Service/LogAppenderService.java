package org.example.Service;

import org.example.Entity.Level;
import org.example.Entity.Log;
import org.example.Entity.Output;

import java.time.LocalDateTime;

public class LogAppenderService {

    private static LogAppenderService instance;
    OutputStrategy outputStrategy;

    private LogAppenderService() {

    }

    public static LogAppenderService getInstance() {
        if(instance == null) {
            synchronized (LogAppenderService.class){
                if(instance == null) {
                    instance = new LogAppenderService();
                }
            }
        }
        return instance;
    }


    public void appendLogs(Level logLevel, String message, Output output) {
        Log log = new Log(LocalDateTime.now(), logLevel, message);
        if(output == Output.CONSOLE) {
            outputStrategy = ConsoleOutputStrategy.getInstance();
        }else if(output == Output.FILE) {
            outputStrategy = FileOutputStrategy.getInstance();
        }
        outputStrategy.sendLog(log);
    }
}
