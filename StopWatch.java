package com.mycompany.tugas6pbo;

public class StopWatch {
    private long startTime;
    private long endTime;

    // Constructor (otomatis isi startTime)
    public StopWatch() {
        startTime = System.currentTimeMillis();
    }

    // Method start
    public void start() {
        startTime = System.currentTimeMillis();
    }

    // Method stop
    public void stop() {
        endTime = System.currentTimeMillis();
    }

    // Method ambil selisih waktu
    public long getElapsedTime() {
        return endTime - startTime;
    }
}