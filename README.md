# Design and Analysis of Algorithms. Assignment 3. CityMST

Maven Java project to compute Minimum Spanning Trees (Prim and Kruskal) for given graphs in JSON.

## How to run
1. Place `ass_3_input.json` in project root (or pass path as first argument).
2. Build: `mvn clean package`
3. Run: `java -jar target/Assignment3-DAA-1.0-SNAPSHOT-jar-with-dependencies.jar ass_3_input.json`

The program will write `ass_3_output.json`, which contains the MST results for both graphs using Prim’s and Kruskal’s algorithms.

---

The complete analytical report is in the `REPORT.pdf` file.