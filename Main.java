public class Main {
    
    public static void main(String[] args) {
        SharedCounter shared = new SharedCounter(); //Object that contains the shared element.
        CountUp objOne = new CountUp(shared);
        Thread threadUp = new Thread(objOne); 
        CountDown objTwo = new CountDown(shared);
        Thread threadDown = new Thread(objTwo);
        threadUp.start();
        threadDown.start();
    }
    
}
