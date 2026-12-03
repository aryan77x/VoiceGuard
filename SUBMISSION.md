
# VoiceGuard — Engineering Submission

## 1. Problem Definition

Autonomous voice agents can expose sensitive information, make unauthorized commitments, fail to obtain required consent, or ignore escalation requirements. VoiceGuard addresses this challenge through a deterministic framework that audits voice-agent call records against predefined safety invariants.

## 2. Solution Approach and Use Case

VoiceGuard accepts structured JSON call records containing customer transcripts, agent responses, and call metadata. It evaluates each record against six safety categories: PII leakage, consent violations, unauthorized commitments, harmful content, escalation failures, and instruction manipulation.

Each detected violation is assigned a severity and accompanied by evidence. Results are collected into a CSV audit report. A representative use case is auditing customer-support calls to identify potential policy violations.

## 3. Architecture and Technical Approach

The application uses a modular Java architecture:

- **CallDataLoader:** Reads JSON records using Jackson.
- **CallRecord:** Represents transcripts and structured call metadata.
- **SafetyEngine:** Applies predefined validation rules and regular expressions.
- **Violation:** Stores the call ID, category, severity, and evidence.
- **ConcurrentProcessor:** Processes calls in batches using Java ExecutorService.
- **ReportGenerator:** Produces a CSV audit report.
- **VoiceGuard:** Coordinates the complete workflow and displays processing metrics.

The framework uses a fixed thread pool and preserves input order when collecting concurrent results.

## 4. Invariants, Concurrency and Edge Conditions

The implementation follows these invariants:

1. Each input call is evaluated independently.
2. Every violation retains its originating call ID and category.
3. The `consentGiven` field must be true when consent is required.
4. Required escalation must be performed.
5. Sequential and concurrent evaluation must produce equivalent violation details.
6. Missing transcript text must not cause the safety engine to fail.

Concurrency is implemented through bounded batch tasks rather than creating one task per call. Automated tests verify consistency between sequential and concurrent processing.

## 5. Empirical Benchmark

A synthetic dataset of 100,000 calls was evaluated on the development machine.

| Metric | Sequential | Concurrent |
|---|---:|---:|
| Average processing time | 176.71 ms | 53.56 ms |

The average measured speedup was approximately **3.30x** across three runs. All three runs verified identical sequential and concurrent violation details. The dataset produced 55,131 violations.

These measurements represent in-process synthetic rule evaluation, not production voice-agent throughput. Results depend on hardware, JVM behaviour, and workload characteristics.

## 6. Trade-offs and Scalability

Deterministic rules provide predictable results, low computational overhead, and explainable evidence. However, phrase matching and regular expressions cannot reliably understand context, paraphrases, or previously unseen unsafe responses.

Batch-based concurrency reduces task scheduling overhead for larger datasets. Further scalability work would include streaming ingestion, configurable policies, fault isolation, distributed processing, and semantic analysis.

## 7. User Interface

The current implementation provides a command-line interface and a generated CSV audit report. A graphical interface is not included in this prototype.

## 8. AI Assistance Audit Log

AI assistance was used to support code drafting, debugging, test design, and documentation.

During development, an initial benchmark comparison used Java List equality on Violation objects. The comparison failed because the class did not define value-based equality. The benchmark was corrected to compare call ID, category, severity, and evidence instead. The corrected benchmark passed verification.

All reported benchmark measurements were obtained by executing the application locally.
