# Search Words Engine

A custom-built, lightweight search engine implemented in Java. This project demonstrates core information retrieval concepts, including document indexing, query processing, and result ranking.

## 🔍 Core Components

*   **Engine:** The central controller that manages the indexing and searching processes (`Engine.java`).
*   **Query Processing:** Parsers and handles user search queries (`Query.java`).
*   **Document Modeling:** Represents documents and their content within the system (`Doc.java`).
*   **Matching & Ranking:** Algorithms to find and rank search results (`Match.java`, `Result.java`).
*   **Word Analysis:** Tokenization and processing of individual words (`Word.java`).

## 🛠 Tech Stack

*   **Language:** Java
*   **Build System:** IntelliJ IDEA (implied by `.idea` folder) or standard Java compiler.
*   **Algorithm:** Custom Inverted Index / Keyword Matching (implied).

## 🚀 How to Run

1.  **Compile:**
    Compile the Java files in the `src` directory.
    ```bash
    javac src/engine/*.java
    ```

2.  **Run:**
    Execute the main application (likely `App.java` or `Engine.java`).
    ```bash
    java -cp src engine.App
    ```

## 📂 Project Structure

*   `src/engine/`: Source code for the search logic.
*   `docs/`: Documentation files.
*   `testCases.html`: Test scenarios for validating search results.
*   `questions.txt` & `stopwords.txt`: Data files for input and filtering common words.
