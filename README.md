# SPOS – Two Pass Assembler & Macro Processor (SPPU)

This repository contains the implementation of a Two Pass Assembler and Two Pass Macro Processor developed as part of the **SPOS (System Programming & Operating System)** laboratory course of **Savitribai Phule Pune University (SPPU)**.

The project demonstrates the internal working of system software components used in a microprocessor environment, including generation of tables, intermediate code handling, and machine code production.

---

## Contents

### 1. Two Pass Assembler

#### Pass 1

* Reads Assembly Language Program
* Generates Symbol Table (SYMTAB)
* Generates Literal Table (LITTAB)
* Generates Pool Table (POOLTAB)
* Produces Intermediate Code (IC)

#### Pass 2

* Reads Intermediate Code
* Resolves symbols and literals
* Performs address translation
* Generates final Machine Code

---

### 2. Two Pass Macro Processor

#### Pass 1

* Processes macro definitions
* Creates Macro Name Table (MNT)
* Creates Macro Definition Table (MDT)
* Stores macro parameters

#### Pass 2

* Expands macro calls
* Replaces formal parameters with actual parameters
* Produces expanded source program

---

## Objective

The objective of this project is to understand how assemblers and macro processors work internally and how system software translates assembly language into machine-level instructions.

---

## University

**Savitribai Phule Pune University (SPPU)**
Course: System Programming & Operating System (SPOS)

---

## Author

**Vasudha Sachin Patil**
Computer Engineering Student
Savitribai Phule Pune University (SPPU)

---

## Note

These programs are implemented strictly according to the SPPU practical syllabus and are intended for educational and learning purposes.
