
class A extends Thread {

    public void run() {
        for (int i = 0; i <= 5; i++) {
            if (i == 1) {
                Thread.yield();
            }

            System.out.println("\t form thared A : i = " + i);
        }
        System.out.println("exit form A ");
    }
}

class B extends Thread {

    public void run() {
        for (int j = 0; j <= 5; j++) {
            System.out.println("\t form thread B : j= " + j);
            if (j == 3) {
                break;
            }
        }
        System.out.println("exit form B ");
    }
}

class C extends Thread {

    public void run() {
        for (int k = 0; k <= 5; k++) {
            System.out.println("\t form thread C : k= " + k);
            if (k == 1)
            try {
                sleep(1000);
            } catch (Exception e) {

            }
        }
        System.out.println("exit form C ");
    }
}

public class thards {

    public static void main(String[] args) {
        A threadA = new A();
        B threadB = new B();
        C threadC = new C();
        System.out.println("Start thread A ");
        threadA.start();
        System.out.println("start thread B ");
        threadB.start();
        System.out.println("start thread C ");
        threadC.start();
        System.out.println("End of main thread ");
    }

}
