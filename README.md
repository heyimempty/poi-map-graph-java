# POI Map Graph (Java)

A Java model of a map as a graph of nodes, ways, points of interest (POIs), users and vehicles, held in an in-memory database that answers queries about visits and tags. It is an academic project and builds on the algs4 library (`edu.princeton.cs.algs4`) from Sedgewick and Wayne.

## What it does

- **Map model**: `Node` (a point with an id, tags and a visit history), `Way` (a weighted directed edge between two nodes, with tags and a visit history), `Poi` (a node with a type: `School`, `Museum` or `Park`), `Point` (latitude and longitude) and `Tag` (key and value). `Map` extends algs4's `EdgeWeightedDigraph`.
- **Users and vehicles**: `User`, with the roles `Basic` and `Admin`, each user having a birth date, a log entry and a `Vehicle` (`Car`, `Bus`, `Walk` or `Bike`, with a weight).
- **Database**: `Database` stores points, timestamps, nodes, POIs, ways, users and supported tags, with add, remove and print methods.
- **Queries** on the database:
  - POIs visited, or not visited, by a user in a date range;
  - users that visited a given POI in a date range;
  - POIs nobody visited in a date range;
  - top 5 users by visited POIs and top 5 POIs by visits in a date range;
  - nodes and ways that carry a given tag.
- **Tests**: `ClientTests` has one method per query above. They are plain methods that build sample data and print the result; there is no test framework.

The code does not include route queries such as shortest-path search. `Map` only extends the algs4 digraph, and nothing in `src/` runs a path algorithm on it.

## Tech stack

- Java
- algs4 (`algs4.jar`), not included in this repository

## Project layout

```text
src/ProjetoLP2AED2/
  Database.java        in-memory store and queries
  Map.java             weighted digraph (extends algs4)
  Node.java Way.java Poi.java Point.java Tag.java   map elements
  User.java Basic.java Admin.java Vehicle.java Logs.java   users and vehicles
  POITypes.java VehicleTypes.java                   enumerations
  ClientTests.java     sample data and query checks
```

The `.zargo` file is an ArgoUML class diagram of the model, and the `.iml` file is the IntelliJ IDEA module.

## Build and run

Download `algs4.jar` from https://algs4.cs.princeton.edu/code/ and place it in the project folder. Then, from the repository root (on Windows use `;` instead of `:` in the classpath):

```bash
mkdir -p build
javac -cp algs4.jar -d build src/ProjetoLP2AED2/*.java
java -cp "build:algs4.jar" ProjetoLP2AED2.ClientTests
```

`ClientTests.main` runs `testGetWaysThatHaveTag()` only. Edit `main` to call the other test methods.

## Authors

- Gil Silva
