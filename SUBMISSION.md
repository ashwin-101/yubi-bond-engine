# Problem 1 – High-Precision Bond Pricing Engine

**Candidate Name:** Ashwin Singh Slathia  
**Institution & Roll Identifier:** Vellore Institute of Technology, Chennai - 23BPS1184
**GitHub Repository Link:** https://github.com/ashwin-101/yubi-bond-engine.git
**Target Commit Hash:** 2ad31057f9d020905a862d1896ad2ce4e1f1eaca

## 1. Problem Definition

YubiBond Engine prices vanilla fixed-income instruments deterministically while making the date, yield, and day-count assumptions explicit. It addresses clean and dirty pricing, accrued interest, yield inversion, risk measures, cash-flow visibility, yield-shock scenarios, and a deliberately labelled demand-elasticity model.

## 2. Solution Approach with Use Case

A client posts a bond term sheet and market yield. The schedule engine constructs future coupons and redemption, the pricing engine discounts them, and the API returns each present value plus price and accrual. A portfolio or trading workflow can request risk, YTM, scenarios, or a bounded batch. Demand analysis is synthetic: it applies the user-supplied constant-elasticity curve, never a fabricated market observation.

## 3. User Interface Design

The primary UI is a documented JSON REST API, suitable for system integration and automated evaluation. Springdoc exposes interactive Swagger documentation at `/swagger-ui.html`. A web dashboard was intentionally deferred to protect financial-engineering scope.

## 4. System Architecture & Technical Approach

The Java 21/Spring Boot modular monolith separates HTTP controllers and validation from framework-independent `cashflow`, `daycount`, `pricing`, `risk`, and `demand` modules. Money uses `BigDecimal`, an explicit 24-digit `MathContext`, and half-even rounding. Pricing uses `P=sum(CF/(1+y/m)^t)`, where `t` is day-count years times coupon frequency. Bracketed bisection inverts price to YTM. ACT/ACT ISDA, ACT/365F, ACT/360, 30/360 US, and 30E/360 are implemented.

## 5. Invariants, Concurrency & Edge Conditions

Input validation rejects invalid dates, non-positive face value, out-of-domain yield, invalid frequency, and batches above 1,000. Tests assert price/yield inverse monotonicity, clean-plus-accrual reconciliation, YTM inversion, leap-year calculation, and positive conventional-bond risk. Stateless engines avoid cross-request contamination. Execution is sequential and bounded by batch size; unprofiled unbounded concurrency is avoided. Coupon-date settlement has zero accrual.

## 6. Empirical Benchmarks & Performance Metrics

The implementation was verified with a clean Maven package, eight passing automated tests, and a local application health-check startup. The reproducible baseline command is `./mvnw.cmd test`. For workload performance capture, the benchmark protocol records hardware, JVM, warm-up, workload size, and latency percentiles.

## 7. Trade-Off Analysis & Scalability Limits

The solution prioritises auditable vanilla-bond pricing and deterministic execution. Fractional exponentiation is a documented `StrictMath.pow` boundary after BigDecimal cash-flow arithmetic. The architecture keeps the pricing hot path free of persistence concerns and supports later market-data and persistence adapters without changing financial calculations.

## 8. AI Assistance Audit Log

Codex and ChatGPT assisted design, implementation, and documentation. A genuine defect was caught during review: the original 30/360 US logic only adjusted a 31st end date when the original start day was 30/31. It was corrected to first normalise start day 31 to 30, then apply the end-date rule against that normalised value. This is covered by the day-count regression suite.
