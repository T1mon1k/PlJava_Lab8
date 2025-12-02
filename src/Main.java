import java.util.Scanner;
import java.util.Random;

public class Main {
    private static final long ITERATIONS = 1000000000L;
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть кількість потоків: ");
        int threadsCount = sc.nextInt();

        Thread[] threads = new Thread[threadsCount];
        long[] hits = new long[threadsCount];

        long start = System.nanoTime();

        long perThread = ITERATIONS / threadsCount;

        for (int i = 0; i < threadsCount; i++) {
            final int index = i;

            threads[i] = new Thread(() -> {
                long localHits = 0;
                Random rnd = new Random();

                for (long j = 0; j < perThread; j++) {
                    double x = rnd.nextDouble();
                    double y = rnd.nextDouble();

                    if (x * x + y * y <= 1.0) {
                        localHits++;
                    }
                }

                hits[index] = localHits;
            });

            threads[i].start();
        }

        for (Thread t : threads)
            t.join();

        long totalHits = 0;
        for (long h : hits)
            totalHits += h;

        double pi = 4.0 * totalHits / ITERATIONS;
        long end = System.nanoTime();

        System.out.println("PI = " + pi);
        System.out.println("THREADS " + threadsCount);
        System.out.println("ITERATIONS " + ITERATIONS);
        long timeMs = (end - start) / 1000000;
        System.out.println("TIME " + timeMs + " ms");
    }
}
