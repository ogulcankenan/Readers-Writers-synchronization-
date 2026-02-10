# Readers-Writers 

This project provides a simple Java solution to the classic Readers-Writers problem. The goal is to allow multiple readers to access a shared resource concurrently, while writers must have **exclusive** access. This problem is commonly used to teach synchronization, race conditions, and access control.

**Short problem description:**
Multiple threads may want to read the same data; reads can happen in parallel. However, once a write starts, no other read or write may proceed to avoid data corruption.

## Features
- Semafor tabanlı Read-Write Lock implementasyonu
- Çoklu okuyucu, tekli yazıcı erişim modeli
- Basit CLI (komut satırı) çalıştırma
- Örnek senaryo ile çıktı gözlemi

## Algorithm (Reader-Writer Flow)
Reader flow:
1. `Reader enters`
2. `increments readCount`
3. `first reader locks writer semaphore`
4. `reader reads`
5. `decrements readCount`
6. `last reader releases writer semaphore`
Writer flow:
1. `Writer enters`
2. `locks writer semaphore`
3. `writer writes`
4. `releases writer semaphore`

## How to Run (CLI)
This project consists of plain Java files. No `requirements.txt` is needed.

1. Compile:
```bash
javac ReadWriteLock.java Test.java
```

2. Run:
```bash
java Test
```

After running, the terminal shows interleaved reader/writer outputs and the final `sharedData` value.

## Files
- `ReadWriteLock.java` — Read/write lock built with semaphores
- `Test.java` — Example usage with reader and writer threads

## Notes
- This is a simple educational demo.
- Fairness is not guaranteed; heavy reading can delay writers.
