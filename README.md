# Smart Campus Navigation and Resource Management System (IT7011)

Initial project skeleton: classes, fields and method signatures only. **No functional code yet.**
Every method body is `throw new UnsupportedOperationException("TODO")` and every test is `@Disabled`.

## Open in NetBeans 29
1. File > Open Project > select this folder (it shows the Maven icon).
2. First build needs internet access so Maven can download JUnit 5.
3. Run Project starts `com.smartcampus.Main` (set through the `exec.mainClass` property in `pom.xml`).

## Layout
| Package | Contents |
|---|---|
| `model` | Plain data classes (Building, Resource, TimeSlot, BookingRequest, Course, Route, ...) |
| `structures` | Our own data structures: DynamicArray, SinglyLinkedList, LinkedStack, LinkedQueue, HashTable, MinHeap, BinarySearchTree, Graph |
| `algorithms` | Dijkstra, BFS, DFS, MergeSort, linear/binary search, resource comparators |
| `service` | One service per brief feature; combines structures and algorithms |
| `ui` | Console menus (input/output only, no logic) |

Dependency rule: `ui -> service -> algorithms -> structures`, and `model` is used by all. Never the reverse.

## Rules for the team
* Do not use `java.util` collections (ArrayList, HashMap, PriorityQueue, ...). Only `Comparator`, `Iterator`,
  `Predicate` and similar interfaces are allowed.
* Do not change a public method signature without telling the other members.
* Each file's Javadoc names its owner, explains how it works and why it was designed that way.
  Keep these comments up to date: they feed the project report.

## Submission reminder
Zip (never RAR) named `<stream>_<leaderStudentID>`, e.g. `01_202312345`, containing the Java files and the
report in `.docx`. Leave out `target/`. Only the team leader uploads.
