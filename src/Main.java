import java.util.concurrent.locks.ReentrantLock;

ReentrantLock lock = new ReentrantLock();

public void funcao2() {
    System.out.println("Thread 2: dando play");
    lock.lock();

    try {
        System.out.println("Thread 2: lock");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 2: realizando ação: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }


    } finally {
        System.out.println("thread 2 unlock");
        lock.unlock();
    }
}

void funcao3() {
    lock.lock();

    try {
        System.out.println("Thread 1: lock");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 1: realizando ação: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("thred 1 terminou");
    } finally {
        System.out.println("thread 1: unlock");
        lock.unlock();
    }
}

void funcao4() {
    System.out.println("Thread 2: dando play");
    lock.lock();

    try {
        System.out.println("Thread 2: lock");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread 2: realizando ação: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }


    } finally {
        System.out.println("thread 2 unlock");
        lock.unlock();
    }
}

void main() {
    Thread t1 = new Thread(() -> funcao3());
    Thread t2 = new Thread(() -> funcao4());

    t1.start();
    t2.start();
}