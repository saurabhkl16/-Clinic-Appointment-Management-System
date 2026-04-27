# What is JVM?
Java Virtual Machine (JVM) is responsible for running Java bytecode and making Java platform independent.

## 1. Class Loader
Loads .class files into memory.

### Types:
- Bootstrap ClassLoader
- Extension ClassLoader
- Application ClassLoader

## 2. Runtime Data Areas
- Heap
Stores objects
Shared among threads

- Stack
Stores method calls and local variables
Each thread has its own stack

- Method Area
Stores class metadata, static variables

- PC Register
Stores address of current instruction

## 3. Execution Engine

Executes bytecode using:
- Interpreter
- JIT Compiler