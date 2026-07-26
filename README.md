# java

A collection of core Java concept programs, organized by topic and cleaned up from practice notes into proper, compilable, runnable `.java` files (one public class per file, filename matching class name — required for `javac`/GitHub to build correctly).

All 36 files have been compiled and executed to confirm they produce correct output, especially the OOP examples (encapsulation, inheritance, multilevel inheritance, constructor chaining).

## Folder structure

```
src/
├── basics/            # Ternary operator, if-else, switch-case
│   ├── TernaryOperatorDemo.java
│   ├── Greatest.java
│   ├── ATM.java
│   └── VowelCheck.java
├── loops/              # while, do-while, for
│   ├── WhileLoopIncrement.java
│   ├── WhileLoopDecrement.java
│   ├── WhileLoopEvenSum.java
│   ├── Factorial.java
│   ├── Fibonacci.java
│   ├── DoWhileLoop.java
│   ├── ForLoop.java
│   └── ForLoopBreakContinue.java
├── methods/            # methods, method overloading
│   ├── MethodTypesDemo.java
│   └── MethodOverloadingDemo.java
├── typecasting/
│   └── TypeCastingDemo.java
├── staticdemo/         # static variables, static blocks
│   ├── StaticVariableDemo.java
│   ├── StaticBlockDemo.java
│   └── DigitSumReducer.java
├── nonstatic/          # instance blocks, instance variables
│   ├── InstanceInitializerDemo.java
│   └── StudentBasic.java
├── constructors/       # default, overloaded & chained constructors
│   ├── DefaultConstructorDemo.java
│   ├── StudentConstructorOverload.java
│   └── ConstructorChainingDemo.java
├── oop/
│   ├── encapsulation/  # private fields + getters/setters
│   │   ├── Students.java
│   │   └── StudentUserDemo.java
│   └── inheritance/    # single & multilevel inheritance, super()
│       ├── InheritanceBase.java
│       ├── InheritanceSubclassDemo.java
│       ├── ParentA.java
│       ├── ChildB.java
│       ├── Account.java
│       ├── LoanAccount.java      # extends Account
│       └── HomeLoan.java         # extends LoanAccount (multilevel)
└── collections/        # ArrayList, lambdas, Consumer/Predicate
    ├── ArrayListDemo.java
    ├── ArrayListLambdaDemo.java
    ├── Student.java
    └── StudentMain.java
```

## How to compile & run

Any file with a `main` method can be run directly. Files inside `oop/encapsulation` and `oop/inheritance` use package declarations (`package oop.encapsulation;` / `package oop.inheritance;`), so compile from the `src` folder and run with the full package name.

Compile everything at once:

```bash
cd src
javac -d ../out $(find . -name "*.java")
```

Run a plain (default-package) example, e.g.:

```bash
cd out
java Greatest
```

Run a packaged OOP example, e.g.:

```bash
cd out
java oop.inheritance.HomeLoan
```

Programs that read input (`Scanner`) will prompt you in the console — e.g. `Greatest`, `ATM`, `VowelCheck`, `Factorial`, `Fibonacci`.

## Notes on OOP coverage

- **Encapsulation** — `Students` keeps fields `private` and exposes them only via getters/setters (`oop/encapsulation`).
- **Inheritance** — `InheritanceSubclassDemo extends InheritanceBase` shows static vs instance field inheritance; `ChildB extends ParentA` shows implicit `super()`; `HomeLoan extends LoanAccount extends Account` shows **multilevel inheritance** with explicit `super(...)` constructor chaining.
- **Constructors** — overloading and constructor chaining with `this(...)` are in `constructors/`.
- **Polymorphism (overloading)** — `methods/MethodOverloadingDemo.java`.

Each file was fixed for issues present in the original notes (missing braces, `this` vs field-name bugs, non-existent `package EC050A;` references, duplicate class names across snippets) so that everything compiles and runs standalone.
