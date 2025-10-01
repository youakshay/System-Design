package org.example.Service;

import org.example.Entity.Log;

import java.util.HashSet;
import java.util.Set;

public class FileOutputStrategy implements OutputStrategy{
    public static FileOutputStrategy instance;
    Set<Log> logStore = new HashSet<>();

    private FileOutputStrategy(){

    }

    public static FileOutputStrategy getInstance(){
        if(instance == null) {
            synchronized (FileOutputStrategy.class){
                if(instance == null) {
                    instance = new FileOutputStrategy();
                }
            }
        }
        return instance;
    }

    @Override
    public void sendLog(Log log) {
        logStore.add(log);
        for(var x: logStore) {
            System.out.print(x.getLogLevel());
            System.out.print(x.getTimestamp());
            System.out.print(x.getMessage());
            System.out.println();
        }
    }
}
