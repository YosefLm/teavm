import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public final class Case17 {
    private static void expectNullPointer(Runnable submit) {
        try {
            submit.run();
            throw new AssertionError("Expected a NullPointerException for a null task");
        } catch (NullPointerException expected) {
            // Every submit overload must reject a null task immediately.
        }
    }

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newCachedThreadPool();
        Future<Integer> result;
        Future<?> plain;
        Future<String> supplied;
        boolean[] ran = new boolean[2];
        try {
            expectNullPointer(() -> pool.submit((Callable<Integer>) null));
            expectNullPointer(() -> pool.submit((Runnable) null));
            expectNullPointer(() -> pool.submit(null, "unused"));
            result = pool.submit(() -> 42);
            plain = pool.submit(() -> { ran[0] = true; });
            supplied = pool.submit(() -> { ran[1] = true; }, "done");
        } finally {
            pool.shutdown();
        }
        if (!pool.isShutdown() || result.get(2, TimeUnit.SECONDS) != 42
                || plain.get(2, TimeUnit.SECONDS) != null || !ran[0]
                || !"done".equals(supplied.get(2, TimeUnit.SECONDS)) || !ran[1]
                || !pool.awaitTermination(2, TimeUnit.SECONDS) || !pool.isTerminated()) {
            throw new AssertionError("Submitted work must survive orderly shutdown");
        }
        System.out.println("PASS:Case17");
    }
}
