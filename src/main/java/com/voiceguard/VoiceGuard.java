
package com.voiceguard;

import java.util.ArrayList;
import java.util.List;

public class VoiceGuard {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("          VOICEGUARD SYSTEM");
        System.out.println("========================================");

        try {

            // Step 1: Load JSON conversations
            CallDataLoader loader = new CallDataLoader();

            List<CallRecord> calls =
                    loader.loadCalls("data/sample_calls.json");

            System.out.println("\nTotal Calls Loaded: " + calls.size());

            // Step 2: Initialize safety engine
            SafetyEngine engine = new SafetyEngine();

            // Step 3: Initialize concurrent processor
            ConcurrentProcessor processor =
                    new ConcurrentProcessor();

            // Step 4: Process calls concurrently
            long startTime = System.nanoTime();

            List<List<Violation>> results =
                    processor.process(calls, engine);

            long endTime = System.nanoTime();

            // Step 5: Collect and display results
            List<Violation> allViolations =
                    new ArrayList<>();

            int totalViolations = 0;

            for (int i = 0; i < calls.size(); i++) {

                CallRecord call = calls.get(i);

                List<Violation> violations = results.get(i);

                allViolations.addAll(violations);

                totalViolations += violations.size();

                System.out.println("\n========================================");
                System.out.println("CALL ID: " + call.getCallId());
                System.out.println("VIOLATIONS FOUND: " + violations.size());
                System.out.println("----------------------------------------");

                if (violations.isEmpty()) {

                    System.out.println("No violations detected.");

                } else {

                    for (Violation violation : violations) {

                        violation.displayViolation();

                    }
                }
            }

            // Step 6: Generate audit report
            ReportGenerator reportGenerator =
                    new ReportGenerator();

            reportGenerator.generateReport(
                    calls, allViolations
            );

            // Step 7: Performance summary
            double processingTime =
                    (endTime - startTime) / 1_000_000.0;

            double throughput = processingTime > 0
                    ? calls.size() / (processingTime / 1000.0)
                    : 0;

            System.out.println("\n========================================");
            System.out.println("          AUDIT SUMMARY");
            System.out.println("========================================");

            System.out.println("Total Calls Processed : " + calls.size());
            System.out.println("Total Violations      : " + totalViolations);

            System.out.printf("Processing Time       : %.3f ms%n",
                    processingTime);

            System.out.printf("Throughput             : %.2f calls/sec%n",
                    throughput);

            System.out.println("\nVoiceGuard audit completed.");

        } catch (Exception e) {

            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();

        }
    }
}
