import java.util.concurrent.locks.ReentrantLock;

ReentrantLock lock = new ReentrantLock();

void funcao3() {
    lock.lock();

    try {
        System.out.println("Thread 1: lock");

        for (int i = 1; i <= 10; i++) {
            System.out.println("Thread 1: realizando ação: " + i);
            if (i == 3) {
                lock.unlock();
                System.out.println("Thread 1: saindo do lock");
            }

            if (i == 6) {
                System.out.println("Thread 1: voltando ao lock");
                
                lock.lock();
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("thred 1 terminou");
    } finally {
        System.out.println("thread 1: unlock");
    }
}

void funcao4() {
    System.out.println("Thread 2: dando play");
    lock.lock();

    try {
        System.out.println("Thread 2: lock");

        for (int i = 1; i <= 10; i++) {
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

    //Teste de concorrencia com lock e desclock durante a execução
    t1.start();
    t2.start();
}