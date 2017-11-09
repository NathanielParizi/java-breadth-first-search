# Breadth-first search in Java

BFS uses a first-in, first-out queue to explore one distance layer at a time.

**Binary tree level order.** At the start of each level, record the queue size. Remove exactly that many nodes, adding their children at the back for the next level. Enqueuing left before right preserves left-to-right order. An empty tree returns an empty list.

**Shortest paths from one or more sources.** Seed the queue with each distinct source at distance zero. The first time an edge reaches an undiscovered vertex, record its distance before enqueuing it. Since the queue processes shorter paths first and each edge costs one step, the recorded distance is the fewest edges from any source. Cycles and duplicate sources cannot enqueue a vertex twice.

The graph uses adjacency lists indexed by vertex ID. Supply valid vertex IDs. The example starts at both ends of the path 0–1–2–3. Vertices 1 and 2 are each one step from a source, while isolated vertex 4 keeps the unreachable marker of -1.

## Big O complexity

| Example | Worst-case time | Auxiliary space | Output space |
| --- | --- | --- | --- |
| Tree level order | O(n) | O(w) | O(n) |
| Graph distances | O(s + V + E) | O(V) | O(V) |

Here n is the node count and w is the maximum tree width. V and E count graph vertices and adjacency entries, and s counts supplied sources including duplicates. With one source, graph traversal takes O(V + E) time.

## Run

```sh
javac BreadthFirstSearch.java
java BreadthFirstSearch
```

Expected output

```text
[[2], [1, 3]]
[0, 1, 1, 0, -1]
```
