public class CountUp  implements Runnable{
    private SharedCounter counter;

    public CountUp(SharedCounter counter) {
        this.counter = counter;
    }
    public void run() {
        for (int i = 0; i < 20; i++){
            synchronized(counter){
                counter.value++;
                System.out.println(counter.value);
            }
        }
    }
}
