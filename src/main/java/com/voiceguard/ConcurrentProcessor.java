
package com.voiceguard;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentProcessor {

    public List<List<Violation>> process(
            List<CallRecord> calls,
            SafetyEngine engine) throws Exception {

        List<List<Violation>> allResults = new ArrayList<>();

        if (calls == null || calls.isEmpty()) {
            return allResults;
        }

        int threads = Math.max(
                1,
                Math.min(calls.size(),
                        Runtime.getRuntime().availableProcessors())
        );

        // Create a limited number of batches
        int numberOfBatches = Math.min(calls.size(), threads * 4);
        int batchSize = (int) Math.ceil(
                (double) calls.size() / numberOfBatches
        );

        ExecutorService executor =
                Executors.newFixedThreadPool(threads);

        try {
            List<Callable<List<List<Violation>>>> tasks =
                    new ArrayList<>();

            for (int start = 0; start < calls.size();
                    start += batchSize) {

                final int from = start;
                final int to = Math.min(
                        start + batchSize, calls.size()
                );

                tasks.add(() -> {
                    List<List<Violation>> batchResults =
                            new ArrayList<>();

                    for (int i = from; i < to; i++) {
                        batchResults.add(
                                engine.evaluate(calls.get(i))
                        );
                    }

                    return batchResults;
                });
            }

            // Execute batches concurrently
            List<Future<List<List<Violation>>>> futures =
                    executor.invokeAll(tasks);

            // Collect results in original input order
            for (Future<List<List<Violation>>> future : futures) {
                allResults.addAll(future.get());
            }

        } finally {
            executor.shutdown();
        }

        return allResults;
    }
}
