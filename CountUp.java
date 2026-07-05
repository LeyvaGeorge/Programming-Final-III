public class CountUp  implements Runnable{

    private SharedCounter counter;

    public CountUp(SharedCounter counter) {
        this.counter = counter;
    }

    public void run() {
        for (int i = 0; i < 20; i++){
            counter.setValue(i);
            System.out.println("Up: " + i);
            try { 
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        counter.markUpFinished(); //Signals that the counting up is finished
    }
}