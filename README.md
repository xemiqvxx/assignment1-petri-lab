# Petri Lab: Grow Your First Colony

## 1. Project Description

This project is a simple simulation of microbes in a Petri dish.
Microbes can eat, lose energy, divide and die.
The PetriDish class manages microbes using an array.
The project also includes tests to check how the program works.

## 2. Compile and Run

Requirements: Java 17 or newer.

Compile:
```bash
javac -d out src/*.java
```

Run the simulation:
```bash
java -cp out Main
```

Run the tests:
```bash
java -cp out PetriTests
```
## 3. Screenshots

### Main Output

![Main Output 1](docs/screenshots/main1.png)

![Main Output 2](docs/screenshots/main2.png)

### Test Results

![Tests](docs/screenshots/tests.png)

## 4. Questions

### Why are there no setters for species, energy and generation?

The species of a microbe does not change. Energy changes through special methods, and generation increases when a microbe divides.

### Why does tick() save the value of before?

The before variable saves the number of microbes at the beginning of the tick. It prevents new microbes from being processed in the same tick. New microbes start living in the next tick.

### What bug did I encounter and how did I fix it?

I declared the variable m4 twice in PetriTests. It caused a compilation error. I fixed it by removing the duplicate variable.

## 5. AI Usage

I used ChatGPT to understand Java and OOP, find errors,
and get code examples. It helped me with Microbe, PetriDish,
Main, PetriTests, the UML diagram, Git and README.