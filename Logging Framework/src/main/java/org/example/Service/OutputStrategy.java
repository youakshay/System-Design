package org.example.Service;

import org.example.Entity.Log;

public interface OutputStrategy {
    void sendLog(Log log);
}
