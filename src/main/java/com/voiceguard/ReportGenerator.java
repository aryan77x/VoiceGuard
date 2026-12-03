
package com.voiceguard;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ReportGenerator {

    public void generateReport(
            List<CallRecord> calls,
            List<Violation> violations) throws IOException {

        Path outputDirectory = Path.of("output");

        Files.createDirectories(outputDirectory);

        Path reportFile = outputDirectory.resolve("audit_report.csv");

        Set<String> flaggedCalls = new HashSet<>();

        try (BufferedWriter writer = Files.newBufferedWriter(
                reportFile, StandardCharsets.UTF_8)) {

            writer.write("Call ID,Status,Category,Severity,Evidence");
            writer.newLine();

            for (Violation violation : violations) {

                flaggedCalls.add(violation.getCallId());

                writer.write(
                    csv(violation.getCallId()) + ","
                    + "VIOLATION,"
                    + csv(violation.getCategory()) + ","
                    + csv(violation.getSeverity()) + ","
                    + csv(violation.getEvidence())
                );

                writer.newLine();
            }

            // Include calls with no detected violations
            for (CallRecord call : calls) {

                if (!flaggedCalls.contains(call.getCallId())) {

                    writer.write(
                        csv(call.getCallId())
                        + ",PASS,,,No violations detected"
                    );

                    writer.newLine();
                }
            }
        }

        System.out.println("\nAudit report saved to: "
                + reportFile.toAbsolutePath());
    }

    // Escape values for CSV format
    private String csv(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
