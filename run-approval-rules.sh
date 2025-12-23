#!/usr/bin/env bash
set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
ENDPOINT="$BASE_URL/api/start-approval"

run_case () {
  local name="$1"
  local payload="$2"

  echo "============================================================"
  echo "CASE: $name"
  echo "POST $ENDPOINT"
  echo "PAYLOAD: $payload"
  echo "------------------------------------------------------------"

  # Print body + status without jq
  curl -sS -X POST "$ENDPOINT" \
    -H "Content-Type: application/json" \
    -d "$payload" \
    -w "\nHTTP_STATUS:%{http_code}\n"

  echo
}

# 01 - Happy path (adult, stable income, local transactions)
run_case "01_happy_path" '{"age":28,"incomeMonthly":15000000,"country":"ID","transactions":[{"amount":250000,"category":"GROCERIES","channel":"CARD","timestamp":"2025-12-01T10:15:00"},{"amount":1200000,"category":"ELECTRONICS","channel":"ONLINE","timestamp":"2025-12-05T18:45:00"}]}'

# 02 - Underage (should reject)
run_case "02_underage" '{"age":17,"incomeMonthly":15000000,"country":"ID","transactions":[{"amount":100000,"category":"GROCERIES","channel":"CASH","timestamp":"2025-12-02T09:00:00"}]}'

# 03 - Exactly boundary adult (age 18)
run_case "03_age_boundary_18" '{"age":18,"incomeMonthly":8000000,"country":"ID","transactions":[{"amount":50000,"category":"TRANSPORT","channel":"CARD","timestamp":"2025-12-03T08:00:00"}]}'

# 04 - Low income but adult
run_case "04_low_income" '{"age":30,"incomeMonthly":1500000,"country":"ID","transactions":[{"amount":75000,"category":"GROCERIES","channel":"CASH","timestamp":"2025-12-04T12:00:00"}]}'

# 05 - Very high income (potentially approve)
run_case "05_high_income" '{"age":35,"incomeMonthly":80000000,"country":"ID","transactions":[{"amount":1500000,"category":"TRAVEL","channel":"CARD","timestamp":"2025-12-05T15:30:00"}]}'

# 06 - Empty transactions (edge case)
run_case "06_empty_transactions" '{"age":29,"incomeMonthly":12000000,"country":"ID","transactions":[]}'

# 07 - Many small transactions (volume pattern)
run_case "07_many_small_txns" '{"age":32,"incomeMonthly":10000000,"country":"ID","transactions":[{"amount":10000,"category":"SNACKS","channel":"CASH","timestamp":"2025-12-01T09:00:00"},{"amount":12000,"category":"SNACKS","channel":"CASH","timestamp":"2025-12-01T10:00:00"},{"amount":9000,"category":"SNACKS","channel":"CASH","timestamp":"2025-12-01T11:00:00"},{"amount":15000,"category":"SNACKS","channel":"CASH","timestamp":"2025-12-01T12:00:00"},{"amount":11000,"category":"SNACKS","channel":"CASH","timestamp":"2025-12-01T13:00:00"}]}'

# 08 - Single very large transaction (large ticket risk)
run_case "08_single_large_txn" '{"age":31,"incomeMonthly":12000000,"country":"ID","transactions":[{"amount":250000000,"category":"LUXURY","channel":"ONLINE","timestamp":"2025-12-06T21:00:00"}]}'

# 09 - Multiple large transactions (accumulated exposure)
run_case "09_multiple_large_txns" '{"age":40,"incomeMonthly":25000000,"country":"ID","transactions":[{"amount":90000000,"category":"JEWELRY","channel":"CARD","timestamp":"2025-12-05T14:20:00"},{"amount":85000000,"category":"JEWELRY","channel":"CARD","timestamp":"2025-12-06T16:10:00"}]}'

# 10 - Foreign country (non-ID)
run_case "10_foreign_country" '{"age":30,"incomeMonthly":20000000,"country":"US","transactions":[{"amount":500000,"category":"GROCERIES","channel":"CARD","timestamp":"2025-12-02T17:00:00"}]}'

# 11 - Invalid country code format (robustness)
run_case "11_invalid_country_code" '{"age":30,"incomeMonthly":20000000,"country":"INDONESIA","transactions":[{"amount":500000,"category":"GROCERIES","channel":"CARD","timestamp":"2025-12-02T17:00:00"}]}'

# 12 - Borderline income + moderate spending
run_case "12_borderline_income_spend" '{"age":26,"incomeMonthly":5000000,"country":"ID","transactions":[{"amount":2500000,"category":"SHOPPING","channel":"ONLINE","timestamp":"2025-12-07T20:00:00"}]}'

# 13 - High cash withdrawals pattern (risk)
run_case "13_high_cash_withdrawals" '{"age":33,"incomeMonthly":12000000,"country":"ID","transactions":[{"amount":3000000,"category":"CASH_WITHDRAWAL","channel":"ATM","timestamp":"2025-12-01T08:10:00"},{"amount":3000000,"category":"CASH_WITHDRAWAL","channel":"ATM","timestamp":"2025-12-02T08:10:00"},{"amount":3000000,"category":"CASH_WITHDRAWAL","channel":"ATM","timestamp":"2025-12-03T08:10:00"}]}'

# 14 - Frequent online transactions (velocity)
run_case "14_high_velocity_online" '{"age":27,"incomeMonthly":9000000,"country":"ID","transactions":[{"amount":400000,"category":"SHOPPING","channel":"ONLINE","timestamp":"2025-12-08T10:00:00"},{"amount":420000,"category":"SHOPPING","channel":"ONLINE","timestamp":"2025-12-08T10:05:00"},{"amount":380000,"category":"SHOPPING","channel":"ONLINE","timestamp":"2025-12-08T10:10:00"},{"amount":410000,"category":"SHOPPING","channel":"ONLINE","timestamp":"2025-12-08T10:15:00"}]}'

# 15 - Suspicious merchant category (GAMBLING-like)
run_case "15_high_risk_category" '{"age":29,"incomeMonthly":15000000,"country":"ID","transactions":[{"amount":2000000,"category":"GAMBLING","channel":"ONLINE","timestamp":"2025-12-09T23:40:00"}]}'

# 16 - Alcohol/tobacco category (policy/risk)
run_case "16_policy_sensitive_category" '{"age":34,"incomeMonthly":15000000,"country":"ID","transactions":[{"amount":800000,"category":"TOBACCO","channel":"CARD","timestamp":"2025-12-10T19:30:00"}]}'

# 17 - Income high but spending exceeds income (affordability)
run_case "17_spend_exceeds_income" '{"age":36,"incomeMonthly":12000000,"country":"ID","transactions":[{"amount":9000000,"category":"RENT","channel":"BANK_TRANSFER","timestamp":"2025-12-01T07:00:00"},{"amount":6000000,"category":"SHOPPING","channel":"ONLINE","timestamp":"2025-12-02T21:00:00"}]}'

# 18 - Minimal adult + 0 income (edge)
run_case "18_zero_income" '{"age":22,"incomeMonthly":0,"country":"ID","transactions":[{"amount":50000,"category":"GROCERIES","channel":"CASH","timestamp":"2025-12-03T11:00:00"}]}'

# 19 - Extreme values (stress)
run_case "19_extreme_values" '{"age":65,"incomeMonthly":999999999,"country":"ID","transactions":[{"amount":999999999,"category":"BUSINESS","channel":"BANK_TRANSFER","timestamp":"2025-12-11T09:45:00"}]}'

# 20 - Missing/nullable-like behavior: transactions with small set
run_case "20_simple_one_txn" '{"age":30,"incomeMonthly":10000000,"country":"ID","transactions":[{"amount":100000,"category":"TRANSPORT","channel":"CARD","timestamp":"2025-12-12T08:30:00"}]}'

echo "DONE: 20 cases executed."
echo "Tip: override base url with: BASE_URL=http://localhost:8080 ./start-approval-tests.sh"
