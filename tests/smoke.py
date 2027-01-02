"""Run from the repository root with Python 3 and JDK 11+."""
from pathlib import Path
from subprocess import run
from tempfile import TemporaryDirectory

def matches(actual, expected):
    if expected.isdigit():
        return actual.split()[-1:] == [expected]
    return actual == expected or actual.endswith("\n" + expected) or actual.endswith(": " + expected)


cases = [
    ("For.DigitCount", 100, "3"),
    ("For.SmallestDigit", 0, "0"),
    ("For.DigitProduct", 0, "0"),
    ("For.ArmstrongNumber", 9474, "Armstrong Number"),
    ("For.ArmstrongNumber", 100, "Not an Armstrong Number"),
    ("For.NumberSum", 100000, "5000050000"),
    ("DoWhile.Palindrome", 121, "Palindrome"),
    ("DoWhile.Palindrome", 12, "Not a palindrome"),
    ("DoWhile.EvenNumber", 6, "2\n4\n6"),
    ("DoWhile.OddNumber", 6, "1\n3\n5"),
    ("DoWhile.OnetoNsum", -1, "0"),
    ("While.PrintHowManyNumbers", 0, "1"),
    ("While.firstn", -2147483648, "2"),
]
for group in ("For", "DoWhile"):
    cases.extend([
        (group + ".Factorial", 20, "2432902008176640000"),
        (group + ".Factorial", 0, "1"),
        (group + ".DigitProduct", -123, "6"),
    ])
for program in ("For.CheckPrimeNumber", "DoWhile.PrimeNumber"):
    for number in [-7, 0, 1, 2, 3, 4, 49, 97, 2147483647]:
        expected = "Prime Number" if number in (2, 3, 97, 2147483647) else "Not Prime"
        cases.append((program, number, expected))

with TemporaryDirectory() as out:
    sources = sorted(str(p) for p in Path(".").glob("*/*.java"))
    run(["java", "-m", "jdk.compiler/com.sun.tools.javac.Main", "-d", out, *sources], check=True)
    for name, number, expected in cases:
        result = run(["java", "-cp", out, "loops." + name], input=str(number) + "\n",
                     text=True, capture_output=True, check=True, timeout=5)
        actual = result.stdout.strip().replace("\r\n", "\n")
        if not matches(actual, expected):
            raise AssertionError((name, number, expected, actual))
    print(f"{len(sources)} sources compiled, {len(cases)} checks passed")
