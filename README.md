# Build Tools Comparison Project

This project is a playground for comparing **Maven** and **Gradle** in the Java ecosystem. By implementing equivalent multi-module structures, it highlights their differences in dependency management, build lifecycles, and performance. 

We use **Taskfile** as a unified runner to orchestrate commands across both projects.

## Project Structure
- `maven-bom-project/`: Demonstrates Maven's XML configuration (`pom.xml`), BOM usage, and rigid build lifecycle.
- `gradle-bom-project/`: Demonstrates Gradle's Groovy/Kotlin DSL, advanced Dependencies API, and performance optimizations (incremental builds, caching).

## Maven vs. Gradle Summary

| Feature | Maven | Gradle |
| :--- | :--- | :--- |
| **Configuration** | XML (`pom.xml`) | Groovy/Kotlin (`build.gradle`) |
| **Philosophy** | Convention over Configuration | Flexibility and Performance |
| **Speed** | Moderate | Fast (Incremental & Caching) |
| **Learning Curve**| Low | Medium to High |
| **Best For** | Standardized, predictable builds | Complex projects needing high performance/customization |

## Getting Started

This repository uses [Task](https://taskfile.dev/) to simplify commands. 

- **Run the Maven Project**:
  ```bash
  task maven-run
  ```
- **Run the Gradle Project**:
  ```bash
  task gradle-run
  ```



