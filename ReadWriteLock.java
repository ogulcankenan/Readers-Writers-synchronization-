import java.util.concurrent.Semaphore;

public class ReadWriteLock {

	    // Provided semaphore: we use it as a mutex to protect readCount updates
	    private final Semaphore S = new Semaphore(1);

	    // Resource lock: writers need exclusive access; readers lock it collectively
	    private final Semaphore wrt = new Semaphore(1);

	    private int readCount = 0;

	    public void readLock() {
	        try {
	            S.acquire();
	            readCount++;
	            if (readCount == 1) {
	                wrt.acquire(); // first reader blocks writers
	            }
	            S.release();
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }

	    public void readUnLock() {
	        try {
	            S.acquire();
	            readCount--;
	            if (readCount == 0) {
	                wrt.release(); // last reader allows writers
	            }
	            S.release();
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }

	    public void writeLock() {
	        try {
	            wrt.acquire(); // exclusive access
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }

	    public void writeUnLock() {
	        wrt.release();
	    }
	}


