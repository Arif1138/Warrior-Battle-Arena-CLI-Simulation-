# Warrior Battle Arena

A Java console simulation with Turkish prompts. Create a group of warriors, choose a target by number and apply damage or healing. The program prints the roster after each action.

## Build and run

From the repository root, use a JDK with UTF-8 source support.

```bash
javac -encoding UTF-8 -d out GelismisArena.java
java -cp out myjavaproject.GelismisArena
```

The source declares the package `myjavaproject`. The `-d out` option places the compiled classes in the corresponding package directory.

## Try a round

Create two warriors. Choose `1`, select the first warrior and enter `30`. Their health should drop from 100 to 70. Choose `2` for the same warrior and enter `50`. Healing stops at 100. Choose `0` to exit.

[GelismisArena.java](GelismisArena.java) contains the warrior state and the menu loop. Use positive integer amounts. Input validation for negative and non-numeric values is a useful next step.
