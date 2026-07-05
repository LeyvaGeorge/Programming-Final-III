
public class CountDown implements Runnable {

    private SharedCounter counter;

    public CountDown(SharedCounter counter){
        this.counter = counter;
    }

    public void run() {
        // wait for flag
        while(!counter.isUpFinished()){
            try{
                Thread.sleep(20);
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }
        for (int i = 20; i >= 0; i--) {
            counter .setValue(i);
            System.out.println("Down: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    } 
}