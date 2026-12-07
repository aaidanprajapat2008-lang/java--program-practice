
class multi1 extends Thread {

    public void start() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("/tForm Thread 1: " + i);
        }
    }
}

class multi2 implements Runnable {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("/tForm Thread 2: " + i);
        }
    }
}

class runthread {

    public static void main(String args[]) {
        multi1 m1 = new multi1();
        m1.start();
        Thread m2 = new Thread(new multi2());
        m2.start();
    }
}
