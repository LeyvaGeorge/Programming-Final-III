
public class CountDown implements Runnable {

    private SharedCounter counter;

    public CountDown(SharedCounter counter){
        this.counter = counter;
    }

    public void run() {
        while( counter.value <20){
            try{
                Thread.sleep(20);

            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }

        while(counter.value > 0) {
            synchronized(counter) {
                counter.value--;
                System.out.println(counter.value);
            }
        }
    }
    
}
