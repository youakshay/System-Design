package org.example;

import org.example.Entity.Level;
import org.example.Entity.Output;
import org.example.Service.LogAppenderService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LogAppenderService logAppenderService = LogAppenderService.getInstance();

        logAppenderService.appendLogs(Level.DEBUG, "Facing issue on line 13", Output.FILE);
        logAppenderService.appendLogs(Level.INFO, "Upload succeeded", Output.CONSOLE);
        logAppenderService.appendLogs(Level.WARNING, "Line 25 can throw exception", Output.FILE);
        logAppenderService.appendLogs(Level.INFO, "Download succeeded", Output.FILE);

    }
}