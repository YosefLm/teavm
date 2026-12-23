/*
 *  Copyright 2026 TeaVM contributors.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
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
        ExecutorService pool = Executors.newCachedThreadPool(task -> new Thread(task, "unciv-worker"));
        Future<Integer> result;
        Future<?> plain;
        Future<String> supplied;
        boolean[] ran = new boolean[2];
        try {
            expectNullPointer(() -> pool.submit((Callable<Integer>) null));
            expectNullPointer(() -> pool.submit((Runnable) null));
            expectNullPointer(() -> pool.submit(null, "unused"));
            result = pool.submit(() -> {
                if (!"unciv-worker".equals(Thread.currentThread().getName())) {
                    throw new AssertionError("Expected the supplied thread factory");
                }
                return 42;
            });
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
