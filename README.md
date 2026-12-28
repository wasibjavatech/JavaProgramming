# Java loop exercises

Compare [for](For), [while](While) and [do-while](DoWhile) loops using small console programs. These exercises read numbers locally and have no login or token flow.

## Run a prime check

From the repository root with a JDK installed, run

```sh
mkdir -p out
javac -d out For/CheckPrimeNumber.java DoWhile/PrimeNumber.java
java -cp out loops.For.CheckPrimeNumber
java -cp out loops.DoWhile.PrimeNumber
```

Enter one integer per run. Try -7, 0, 1, 4 and 49 (not prime), then 2, 3, 97 and 2147483647 (prime).

Both versions stop when the divisor exceeds the square root. Integer division in `i <= n / i` avoids overflow from multiplying two large integers.

## Regression checks

Run `python tests/smoke.py` from this directory with Python 3 and JDK 11+ on your path. The script compiles to a temporary directory and runs console examples.

Digit calculations ignore the minus sign. Reversals preserve it. Both factorial programs accept 0 through 20 to keep the result within a signed Java long.
