
class A extends Thread {

    public void run() {
        for (int i = 0; i <= 5; i++) {
            System.out.println("/t Form Thread A: " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class ThreadClass {

    public static void main(String args[]) {
        A a = new A();
        a.start();
    }
}
