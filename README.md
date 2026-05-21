# SCF Bug Hunt 🐛

A small Java + Spring Boot project loosely based on QUALCO's Supply Chain Finance domain.

It contains exactly **7 bugs** of varying difficulty, planted on purpose. Your job is to find them.

## How it's played

This repo is your reference. The actual game runs as a **Mentimeter** quiz:

1. Argiris will start the Mentimeter. Join at **mentimeter.com** with the PIN he reads out.
2. Each question names a class file (e.g. *"What's the bug in `DiscountCalculator.java`?"*).
3. You'll see 4 multiple-choice options. Each option points at a **specific line** with a **brief description** of the alleged bug. Pick the right one.
4. Faster + correct = more points.

## What's planted in here

| # | Difficulty       | Where to look                     |
|---|------------------|-----------------------------------|
| 1 | Easy             | `service/InvoiceService.java`     |
| 2 | Easy             | `util/StatusChecker.java`         |
| 3 | Medium           | `service/DiscountCalculator.java` |
| 4 | Medium           | `service/ReportingService.java`   |
| 5 | Hard             | `util/ConfigLoader.java`          |
| 6 | Hard             | `service/FinancingService.java`   |
| 7 | **Bonus — hard** | `service/InvoiceService.java`     |

Note that `InvoiceService.java` carries two bugs — one easy, one hard — in two different methods.

## Setup

```bash
git clone <this-repo>
cd scf-bug-hunt
# you don't need to run it — some bugs would prevent compilation/runtime
# just open it in IntelliJ and start reading
```

You'll learn more by **reading carefully** than by running it. Several of these bugs are exactly the kind of thing that slip past a code review when you're tired.

## Domain context (for the SCF references)

- **Invoice** — what a supplier issues to a buyer
- **Supplier** — gets paid for goods (e.g. Fournos Olympia the bakery)
- **Buyer** — pays the invoice (e.g. AlphaMart the supermarket chain)
- **Funder/Bank** — pays the supplier early in exchange for the invoice (e.g. AegeanBank)
- **Discount** — small fee the supplier accepts to get paid early

Good luck!

— Argiris
