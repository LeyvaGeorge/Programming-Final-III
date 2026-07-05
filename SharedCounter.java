public class SharedCounter {
    private int value = 0;
    private boolean upFinished = false;

    public synchronized void setValue(int v) {
        value = v;
    }

    public synchronized int getValue() {
        return value;
    }

    public synchronized void markUpFinished() {
        upFinished = true;
    }

    public synchronized boolean isUpFinished() {
        return upFinished;
    }
}
