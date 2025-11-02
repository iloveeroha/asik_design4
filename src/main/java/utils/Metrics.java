package utils;

public class Metrics {
    public long startTime;
    public long endTime;
    public int operations;

    public void start() {
        startTime = System.nanoTime();
    }

    public void stop() {
        endTime = System.nanoTime();
    }

    public long getElapsedMillis() {
        return (endTime - startTime) / 1_000_000;
    }

    public void countOp() {
        operations++;
    }

    @Override
    public String toString() {
        return "Time: " + getElapsedMillis() + " ms, Operations: " + operations;
    }
}
