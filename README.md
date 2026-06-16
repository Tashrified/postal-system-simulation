# Postal System Simulation

A Java-based postal system simulator that models real-world mail delivery operations using data structures and queue management.

## Overview
This project simulates a complete mail delivery workflow from processing to truck routing. It demonstrates practical use of Java collections, object-oriented design, and algorithmic efficiency.

## Features
- **Mail Generation** — Randomly generates 1–50 mail items with dimensions (length, width, height)
- **Mail Processing** — Classifies mail into 3 types based on volume:
  - Envelope (≤ 5 cubic units)
  - Small Package (6–25 cubic units)
  - Large Package (> 25 cubic units)
- **Weight Assignment** — Assigns weight based on mail type (5 lbs, 25 lbs, 50 lbs)
- **Truck Routing** — Distributes processed mail across 3 trucks based on zip codes
- **Weight-Capped Loading** — Trucks have 100 lb capacity; when full, they depart and return with new undelivered mail
- **Dual Queue Management** — Maintains separate queues for processed and unprocessed mail

## Technical Details
- **Data Structures:** LinkedList, Queue
- **OOP Principles:** Encapsulation, single responsibility
- **Design Pattern:** Queue-based workflow simulation

## How to Run
```bash
javac *.java
java Driver
```

## Sample Output
```
Generating 45 mail...
Processing mail...
Sending remaining trucks...
Truck is leaving on route 1 with 8 mail.
Processed Mail: 45
Unprocessed Mail: 0
```
