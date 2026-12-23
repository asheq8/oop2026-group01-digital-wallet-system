# Digital Wallet System / Practical Work 3 — Variant 02 / (Object-Oriented Programming SE-2609)

A console Java application demonstrating encapsulation, controlled getters/setters, and data validation for digital wallet accounts.

## Supported Operations
1. Display all wallets
2. Top up balance (`topUp`)
3. Make a payment (`makePayment`)
4. Check current balance
5. Change payment limit
0. Exit

## Validation Rules
- `username` cannot be null or blank.
- `paymentLimit` must be positive and finite.
- `balance` must be non-negative and finite.
- Transaction amounts must be positive and finite; payments cannot exceed balance or `paymentLimit`.
- Invalid operations leave the previous state unchanged.
- `walletId` and `balance` have no public setters.

## How to Run
```bash
javac src/DigitalWallet.java src/Main.java
java -cp src Main
