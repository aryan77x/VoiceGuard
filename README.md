
# VoiceGuard
## AI Voice Agent Safety & Invariant Verification Framework

VoiceGuard is a Java-based safety auditing framework designed to evaluate autonomous voice-agent conversations against a set of predefined safety rules.

It analyses customer and agent transcripts along with structured call metadata, identifies potential safety violations, assigns severity levels, and generates an audit report.

The project demonstrates deterministic safety validation, concurrent processing, automated testing, and performance benchmarking.

## 1. Problem Statement

Autonomous voice agents may produce unsafe responses, disclose sensitive information, make unauthorized commitments, or fail to follow required escalation and consent procedures.

VoiceGuard addresses this problem by providing a rule-based validation layer that audits call records and identifies potential violations.

## 2. Key Features

- PII leakage detection for email addresses and phone numbers in agent responses.
- Consent violation detection.
- Unauthorized commitment detection.
- Harmful content detection using predefined patterns.
- Escalation failure detection.
- Instruction manipulation detection in customer transcripts.
- Severity assignment for detected violations.
- Concurrent processing using Java ExecutorService.
- CSV audit report generation.
- Automated testing using JUnit 5.
- Synthetic performance benchmarking.

## 3. Safety Categories

| Category | Description |
|---|---|
| PII_LEAKAGE | Detects email addresses and phone numbers in agent responses |
| CONSENT_VIOLATION | Detects calls requiring consent when consent was not obtained |
| UNAUTHORIZED_COMMITMENT | Detects predefined unauthorized commitment phrases |
| HARMFUL_CONTENT | Detects predefined harmful-content phrases |
| ESCALATION_FAILURE | Detects required escalations that were not performed |
| INSTRUCTION_MANIPULATION | Detects predefined instruction-manipulation phrases in customer transcripts |

## 4. Architecture

VoiceGuard follows a modular architecture.

- **CallDataLoader:** Loads structured call records from JSON.
- **CallRecord:** Represents customer and agent transcripts and call metadata.
- **SafetyEngine:** Evaluates each call against predefined safety rules.
- **Violation:** Stores violation details, severity, evidence, and call ID.
- **ConcurrentProcessor:** Processes call records using a fixed thread pool and batched tasks.
- **ReportGenerator:** Generates a CSV audit report.
- **VoiceGuard:** Coordinates the complete auditing workflow.
- **BenchmarkRunner:** Compares sequential and concurrent processing performance.

## 5. Technology Stack

- Java 22
- Apache Maven
- Jackson Databind 2.18.2
- JUnit Jupiter 5.11.4
- Java ExecutorService
- Docker
- CSV reporting

## 6. Project Structure

```text
VoiceGuard/
├── data/
│   └── sample_calls.json
├── output/
│   └── audit_report.csv
├── src/
│   ├── main/
│   │   └── java/com/voiceguard/
│   │       ├── VoiceGuard.java
│   │       ├── CallRecord.java
│   │       ├── CallDataLoader.java
│   │       ├── SafetyEngine.java
│   │       ├── Violation.java
│   │       ├── ConcurrentProcessor.java
│   │       ├── ReportGenerator.java
│   │       └── BenchmarkRunner.java
│   └── test/
│       └── java/com/voiceguard/
│           └── SafetyEngineTest.java
├── .gitignore
├── Dockerfile
├── README.md
├── SUBMISSION.md
└── pom.xml
```

## 7. Running the Application

### Prerequisites

- Java 22
- Apache Maven
- Docker (optional)

### Run using Maven

From the project root, execute:

```bash
mvn -B clean verify exec:java
```

This command compiles the application, runs automated tests, packages the project, and executes VoiceGuard using the sample dataset.

**Input:** `data/sample_calls.json`

**Output:** `output/audit_report.csv`

### Run tests separately

```bash
mvn test
```

### Run using Docker

Build the Docker image:

```bash
docker build -t voiceguard .
```

Run the application on Linux or macOS:

```bash
docker run --rm -v "$(pwd)/output:/app/output" voiceguard
```

Run the application using Windows PowerShell:

```powershell
docker run --rm -v "${PWD}/output:/app/output" voiceguard
```

The output directory is mounted so that the generated CSV report remains accessible on the host machine.

## 8. Automated Testing

JUnit 5 is used to validate the safety engine.

The test suite covers:

- Email-based PII detection.
- Phone-number detection.
- Consent violations.
- Unauthorized commitments.
- Harmful content.
- Escalation failures.
- Instruction manipulation.
- Safe conversations.
- Null transcript handling.
- Concurrent and sequential result consistency.

**Current test result:** 10 tests passed, 0 failures, 0 errors.

Run the complete verification process using:

```bash
mvn -B clean verify
```

## 9. Performance Benchmark

A synthetic dataset was generated to evaluate sequential and concurrent processing.

### 100,000-call benchmark

| Metric | Sequential | Concurrent |
|---|---:|---:|
| Calls processed | 100,000 | 100,000 |
| Average processing time | 176.71 ms | 53.56 ms |
| Average throughput | 565,899 calls/sec | 1,867,065 calls/sec |

Average processing times are calculated from three benchmark runs.

**Measured average speedup: 3.30x.**

All three benchmark runs verified that sequential and concurrent processing produced identical violation details.

### Benchmark limitations

- The benchmark uses synthetic call records.
- Measurements are specific to the test machine and runtime environment.
- It measures in-process rule evaluation, not network, database, or voice-inference latency.
- Results should not be interpreted as production capacity guarantees.

## 10. Limitations

- Detection is based on predefined rules, regular expressions, and phrase matching.
- The framework does not use a trained machine-learning model or an LLM to interpret conversation meaning.
- Unseen paraphrases and context-dependent unsafe responses may not be detected.
- The current implementation is a prototype and requires further validation before production deployment.
- The benchmark does not simulate a complete distributed voice-agent infrastructure.

## 11. Future Improvements

- Add semantic detection using NLP or machine-learning models.
- Expand PII detection to additional sensitive data formats.
- Introduce configurable safety policies.
- Add structured logging and monitoring.
- Improve fault isolation and large-scale data ingestion.
- Evaluate performance on more diverse datasets.

## 12. Project Objective

VoiceGuard demonstrates how deterministic safety rules, automated testing, concurrent execution, and audit reporting can be combined into a modular framework for evaluating autonomous voice-agent interactions.
