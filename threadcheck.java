
class multi1 extends Thread {

    public void run() {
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

class threadcheck {

    public static void main(String args[]) {
        multi1 m1 = new multi1();
        m1.start();
        multi2 m2 = new multi2();
        new Thread(m2).start();
    }
}
