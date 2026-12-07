# Engineering Learning Repository

## About

This is my personal engineering learning repository. It documents hands-on practice in data structures and algorithms, along with notes and implementations from broader software engineering topics as I study them. The focus is on understanding why solutions work, recognizing reusable patterns, and building fundamentals I can apply beyond any one problem—not just collecting answers.

---

## 📚 What This Repository Contains

### Data Structures & Algorithms

Systematic study and implementation of common data structures, algorithms, problem-solving patterns, and their trade-offs.

```text
DSA/
├── 01-Arrays/
├── 02-LinkedLists/
├── 03-StackQueue/
├── 04-BinarySearch/
├── 05-Trees/
└── DSN-Design/  (design problems; separate from the numbered DSA topics)
```

Each problem focuses on understanding:

- The underlying problem
- Brute-force approaches
- Optimized approaches
- Algorithmic patterns
- Time and space complexity
- Why the optimization works
- Common mistakes
- Alternative approaches
- Potential variations and follow-up questions

Where applicable, implementations include links to the original problem for reference.

Detailed DSA progress and section-level notes are maintained in [`DSA/README.md`](DSA/README.md).

The numbered DSA roadmap is tracked separately from design problems: **03 — Stack & Queue** and **04 — Binary Search** are complete for their current problem sets, and **05 — Trees** is up next. `DSA/DSN-Design/` holds design problems such as LRU Cache.

Topic revision guides are available in [`DSA/01-Arrays/README.md`](DSA/01-Arrays/README.md), [`DSA/02-LinkedLists/README.md`](DSA/02-LinkedLists/README.md), [`DSA/03-StackQueue/README.md`](DSA/03-StackQueue/README.md), [`DSA/04-BinarySearch/README.md`](DSA/04-BinarySearch/README.md), and [`DSA/05-Trees/README.md`](DSA/05-Trees/README.md). Topic notes are indexed from each section's notes folder, including [Binary Search notes](DSA/04-BinarySearch/notes/README.md) and [Trees notes](DSA/05-Trees/notes/README.md).

All completed LeetCode and GeeksforGeeks problem links are collected in [`DSA/PROBLEMS.md`](DSA/PROBLEMS.md).

---

### System Design

Study of designing scalable and maintainable software systems.

Topics will include:

- Requirements gathering
- Capacity estimation
- API design
- Database design
- Caching
- Messaging and asynchronous processing
- Distributed systems
- Scalability
- Reliability
- Availability
- Consistency
- Observability
- Security
- System architecture and trade-offs

---

### Java

Deepening knowledge of Java beyond day-to-day application development.

Areas include:

- Core Java
- Object-Oriented Programming
- Collections
- Generics
- Streams
- Concurrency
- JVM fundamentals
- Memory management
- Performance
- Modern Java features
- Design patterns

---

### Backend Engineering

Practical backend engineering concepts and implementations.

Topics may include:

- REST APIs
- Spring Boot
- Database interactions
- Transaction management
- Authentication and authorization
- API design
- Error handling
- Performance
- Distributed services
- Backend architecture

---

### SQL

Practice and notes covering:

- SQL fundamentals
- Joins
- Aggregations
- Subqueries
- Window functions
- Common Table Expressions
- Query optimization
- Database design
- Transactions
- Indexing

---

### AWS & Cloud

Notes, experiments, and implementations related to cloud engineering.

Topics may include:

- AWS fundamentals
- Compute
- Storage
- Databases
- Networking
- IAM
- Serverless architecture
- Monitoring
- Deployment
- Infrastructure concepts

---

### Interview & Engineering Notes

A collection of reusable notes covering:

- Problem-solving approaches
- Technical concepts
- Engineering trade-offs
- Architecture discussions
- Common interview topics
- Behavioral preparation
- Lessons learned from practice

---

## 🧠 Learning Philosophy

The emphasis is on **understanding rather than memorization**.

For algorithmic problems, the general workflow is:

```text
Understand the problem
        ↓
Attempt the problem independently
        ↓
Develop a brute-force solution
        ↓
Identify the bottleneck
        ↓
Look for useful input properties
        ↓
Derive the underlying pattern
        ↓
Derive the optimized solution
        ↓
Analyze complexity
        ↓
Implement
        ↓
Test
        ↓
Commit & push
        ↓
Explore variations
        ↓
Re-solve later
```

A particular emphasis is placed on **pattern recognition**.

The goal is not simply to remember that a particular problem uses a HashMap, Sliding Window, Prefix Sum, Stack, or Dynamic Programming.

Instead, the goal is to recognize **why** a particular technique is appropriate based on:

- The constraints
- The structure of the input
- The operations required
- Mathematical relationships
- State that needs to be maintained
- Invariants that remain true during the algorithm

The same principle is applied to system design and software engineering topics:

> Understand the problem first, then understand why a particular solution works.

---

## 🛠️ Primary Technologies

The repository primarily uses:

- Java
- SQL
- Spring Boot
- JavaScript / TypeScript
- React
- Node.js
- AWS

Additional technologies will be added as they become relevant to the learning process.

---

## 📈 Progress

Progress and next steps are tracked in [`LEARNING-HOME.md`](LEARNING-HOME.md) and each topic's `LEARNING-JOURNAL.md` (not duplicated here). See [`DSA/README.md`](DSA/README.md) for the DSA topic roadmap, topic revision guides (`DSA/<topic>/README.md`), and [`DSA/PROBLEMS.md`](DSA/PROBLEMS.md) for the problem links.

---

## 🔗 Problem References

For problems originating from external platforms, the implementation includes a reference link near the beginning of the source file.

A central index of completed LeetCode and GeeksforGeeks problems is also maintained in [`DSA/PROBLEMS.md`](DSA/PROBLEMS.md).

This keeps the repository useful as a long-term reference while making it easy to revisit the original problem and its constraints.

---

## 🎯 Purpose

This repository is primarily a **personal learning and engineering knowledge base**.

It is intentionally built incrementally:

- Learn a concept
- Attempt it independently
- Implement it
- Understand the trade-offs
- Document the important ideas
- Commit and push the work
- Revisit difficult areas
- Re-solve previously completed problems
- Build upon previous knowledge

The repository will evolve as new concepts are learned and existing ones are revisited at greater depth.
