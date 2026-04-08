# CIS18B-S2026 Week 5 Assignment

## Collections, Iterators, and Data Structure Tradeoffs

**Student Name:** Mahboob Shah Stanikzai

---

## How to Compile and Run

### Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

#### Compile All Assignments

\`\`\`bash
cd week5-exercises
for dir in mini\*/; do
cd $dir
mvn compile
cd ..
done
\`\`\`

#### Run Each Assignment

**Mini 1: Collection Selection Clinic**
\`\`\`bash
cd week5-exercises/mini01-collection-selection-clinic
mvn exec:java
\`\`\`

**Mini 2: ListIterator Agenda Editor**
\`\`\`bash
cd week5-exercises/mini02-list-mechanics-listiterator
mvn exec:java
\`\`\`

**Mini 3: Set Semantics Comparison**
\`\`\`bash
cd week5-exercises/mini03-set-semantics-ordering
mvn exec:java
\`\`\`

**Mini 4: Queue/Deque Workbench**
\`\`\`bash
cd week5-exercises/mini04-queue-deque-workbench
mvn exec:java
\`\`\`

**Mini 5: Map Operations Demo**
\`\`\`bash
cd week5-exercises/mini05-map-core-operations
mvn exec:java
\`\`\`

**Mini 6: Custom Iterator Pattern**
\`\`\`bash
cd week5-exercises/mini06-custom-iterable-iterator-pattern
mvn exec:java
mvn test
\`\`\`

### Key Concepts Demonstrated

- Collection interface selection (List, Set, Map, Queue, Deque)
- ListIterator for safe bidirectional traversal
- Set implementation tradeoffs (HashSet, LinkedHashSet, TreeSet)
- Queue/Deque FIFO and LIFO patterns
- Map lambda operations (merge, compute, forEach)
- Custom Iterable with multiple iterator strategies

### Reflection

Built-in iteration is sufficient for simple linear traversal, but custom iterators
are valuable when multiple traversal strategies or domain-specific ordering is needed.
