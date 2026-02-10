public class Test {

    private static final ReadWriteLock lock = new ReadWriteLock();
    private static int sharedData = 0;

    static class Reader extends Thread {
        private final int id;

        Reader(int id) { this.id = id; }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                lock.readLock();
                try {
                    System.out.println("Reader-" + id + " reads: " + sharedData);
                    Thread.sleep(80);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    lock.readUnLock();
                }

                try { Thread.sleep(60); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        }
    }

    static class Writer extends Thread {
        private final int id;

        Writer(int id) { this.id = id; }

        @Override
        public void run() {
            for (int i = 0; i < 5; i++) {
                lock.writeLock();
                try {
                    int newValue = sharedData + 1;
                    System.out.println("Writer-" + id + " writes: " + newValue);
                    sharedData = newValue;
                    Thread.sleep(120);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    lock.writeUnLock();
                }

                try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread r1 = new Reader(1);
        Thread r2 = new Reader(2);
        Thread r3 = new Reader(3);
        Thread w1 = new Writer(1);

        r1.start();
        r2.start();
        r3.start();
        w1.start();

        r1.join();
        r2.join();
        r3.join();
        w1.join();

        System.out.println("Done. Final sharedData = " + sharedData);
    }
}

