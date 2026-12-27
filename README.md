# Data Structures and Algorithms in Java

Six Java programs, each one built around a classic data structure or algorithm. Most of them include unit tests written with JUnit.

| Project | What it does | Main concept |
|---|---|---|
| [city-shortest-paths](city-shortest-paths) | Finds the shortest route between cities in Guatemala and the center of the road network | Graphs, adjacency matrix, Floyd's algorithm |
| [hospital-priority-queue](hospital-priority-queue) | Decides which patient is seen first, by urgency | Priority queue, built from scratch on a heap and compared with Java's own `PriorityQueue` |
| [dictionary-translator](dictionary-translator) | Translates a text word by word between English, Spanish and French | Binary search tree, hash maps |
| [sorting-algorithms](sorting-algorithms) | Runs gnome, merge, quick, radix and heap sort, with a program to measure their running time | Sorting, benchmarking |
| [stack-calculator](stack-calculator) | Reads an expression from a file and calculates it step by step | Stack, interfaces |
| [radio-simulator](radio-simulator) | Simulates a car radio with AM/FM and favorite stations | Interfaces, input validation |

## Example: shortest route between two cities

```
Enter the city of origin
Mixco

Enter the destination city
Coban

Distance: 241.4
Mixco->VillaNueva->SanJuanSacatepequez->SanPedroCarcha->Coban
```

## How to run

You need Java 11 or later. Run each project from its own folder, because the programs read their data files from there:

```bash
git clone https://github.com/PabloSHerrera/java-data-structures.git
cd java-data-structures/city-shortest-paths
javac -d build src/*.java
java -cp build Main
```

The other projects run the same way, with two differences:

- `hospital-priority-queue` has two versions, `custom-heap` and `java-priority-queue`. When the program asks for a file, type `patients.txt`.
- `sorting-algorithms` starts with `java -cp build Benchmark`.

## Notes

- The calculator works with single-digit numbers and applies the operators in the order they appear.
- The sorting algorithms are adapted from public implementations, credited at the top of each file.

## Authors

Developed by Pablo Herrera in 2022 for the Algorithms and Data Structures course at Universidad del Valle de Guatemala. Some projects were team work:

- **sorting-algorithms:** with Manuel Martínez and Jorge Andrino
- **dictionary-translator** and **hospital-priority-queue:** with Jorge Andrino
- **radio-simulator:** with Pedro Marroquín and José Auyón
