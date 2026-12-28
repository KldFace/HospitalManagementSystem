# Test results

The project was compiled and executed using OpenJDK 21. The automated test entry point
is `hospital.HospitalTests`; its recorded output is in [test-output.txt](test-output.txt).
Test checks use AssertionError on failure, so no external test framework is needed.

| Test scenario | Input | Expected result | Actual result |
|---|---|---|---|
| Create Person, Patient and Doctor objects | Both constructors; two subclasses | Unique IDs | Five distinct IDs, sequential across subclasses — PASS |
| Invalid constructor inputs | Blank/null name, age -1 or 121, blank diagnosis, null specialization, NaN salary, negative balance | Safe defaults | Unknown, 0, Not assigned, 0 — PASS |
| Invalid setters | null name, 121 age, -10/Infinity salary, blank specialization, null diagnosis | Preserve existing values | All invalid setters returned false; original values preserved — PASS |
| Add charge | Patient balance 5000; addCharge(2000) | 7000 | true, 7000 — PASS |
| Pay bill | Balance 7000; payBill(3000) | 4000 | true, 4000 — PASS |
| Excessive payment | Balance 4000; payBill(5000) | Reject, unchanged | false, 4000 — PASS |
| Invalid amounts | 0, -100, NaN, +Infinity, -Infinity for both operations | Reject, unchanged | false for both operations, balance 4000 — PASS |
| Addition overflow | Balance Double.MAX_VALUE; addCharge(Double.MAX_VALUE) | Reject, unchanged | false; balance stayed Double.MAX_VALUE — PASS |
| Full payment | Balance 4000; payBill(4000) | Zero balance | true, 0 — PASS |
| Update doctor's specialization | setSpecialization("Cardiology") | Existing appointment shows new value | Cardiology displayed by appointment and department — PASS |
| Display department and appointment | Existing doctor and patient, date 2027-01-12, room 101 | Linked objects and owned details shown | Correct reference identity and details; menu displayed them — PASS |
| Invalid details | Blank date | Rejected | IllegalArgumentException — PASS |
| Unknown ID and invalid menu input | Menu commands 5 → 999, abc, 99 | Error messages; menu continues | Correct error messages, later Exit handled — PASS |
| Select Exit | 0 | Normal termination | Goodbye!; no crash — PASS |

Additional checks cover age boundaries, zero salary, default constructors, array protection,
different appointment details, invalid menu amounts, wrong object types, displayInfo and
toString behavior. The automated console test supplied menu options 1–8 and 0, including
invalid input, to Main using a simulated input stream.

**Recorded result: all 26 automated checks passed.**
