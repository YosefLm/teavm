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
import java.util.concurrent.CancellationException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class Case18 {
    public static void main(String[] args) throws Exception {
        FutureTask<Integer> completed = new FutureTask<>(() -> 42);
        completed.run();
        if (completed.get(-1, TimeUnit.SECONDS) != 42) {
            throw new AssertionError("A completed result must be available immediately");
        }
        FutureTask<Integer> incomplete = new FutureTask<>(() -> 7);
        try {
            incomplete.get(-1, TimeUnit.SECONDS);
            throw new AssertionError("Expected timeout for incomplete future with negative timeout");
        } catch (TimeoutException expected) {
            // Nonpositive timeouts do not wait.
        }

        boolean[] ran = { false };
        FutureTask<Integer> task = new FutureTask<>(() -> {
            ran[0] = true;
            return 1;
        });
        if (!task.cancel(false)) {
            throw new AssertionError("Cancellation before run must succeed");
        }
        task.run();
        if (ran[0] || !task.isCancelled() || !task.isDone()) {
            throw new AssertionError("A cancelled task must stay cancelled");
        }
        try {
            task.get(1, TimeUnit.SECONDS);
            throw new AssertionError("Expected CancellationException");
        } catch (CancellationException expected) {
            // A cancelled future has no result.
        }
        System.out.println("PASS:Case18");
    }
}
