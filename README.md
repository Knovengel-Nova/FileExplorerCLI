# FileExplorerCLI

A lightweight command-line file explorer built with **Java 21**. Browse directory contents, filter entries by file extension, and sort results by name directly from your terminal.

The project focuses on clean code organization, separation of concerns, and modular software design.

## Features

- **Directory Listing:** List files and directories from a specified path.
- **Extension Filtering:** Filter directory entries by file extension.
- **Sorting:** Sort entries alphabetically by name.
- **Configurable Output:** Display directory contents in a clean, readable text format.
- **Command-Line Arguments:** Configure directory paths, filtering, and sorting directly through CLI arguments.
- **Modular Architecture:** Each responsibility is handled by a dedicated component.

## Tech Stack

| Technology | Purpose                                        |
| ---------- | ---------------------------------------------- |
| Java 21    | Core programming language                      |
| Maven      | Project management and build automation        |
| Java NIO   | Filesystem operations using `Path` and `Files` |

## Project Structure

```text
FileExplorerCLI/
│
├── pom.xml
│
└── src/
    └── main/
        └── java/
            └── com/
                └── amasp/
                    │
                    ├── Main.java
                    │
                    ├── cli/
                    │   ├── CommandParser.java
                    │   └── CommandConfig.java
                    │
                    ├── filesystem/
                    │   └── DirectoryReader.java
                    │
                    ├── filter/
                    │   └── FileFilter.java
                    │
                    ├── sort/
                    │   ├── FileSorter.java
                    │   └── SortType.java
                    │
                    ├── output/
                    │   └── OutputFormatter.java
                    │
                    └── error/
                        └── ErrorHandler.java
```

## Architecture

The application follows a modular design where each component has a clearly defined responsibility.

| Component         | Responsibility                                                  |
| ----------------- | --------------------------------------------------------------- |
| `Main`            | Coordinates the execution flow of the application.              |
| `CommandParser`   | Parses command-line arguments and extracts user configurations. |
| `CommandConfig`   | Stores the configuration obtained from CLI arguments.           |
| `DirectoryReader` | Reads directory contents using Java NIO.                        |
| `FileFilter`      | Filters directory entries based on file extensions.             |
| `FileSorter`      | Sorts directory entries alphabetically by name.                 |
| `SortType`        | Defines the available sorting strategies.                       |
| `OutputFormatter` | Converts the resulting list of paths into readable text output. |
| `ErrorHandler`    | Reserved for error-handling functionality.                      |

### Execution Flow

```text
        Command-Line Arguments
                  |
                  v
           CommandParser
                  |
                  v
            CommandConfig
                  |
                  v
           DirectoryReader
                  |
                  v
            FileFilter
                  |
                  v
             FileSorter
                  |
                  v
           OutputFormatter
                  |
                  v
            Terminal Output
```

Each stage operates on the result produced by the previous stage, keeping the application logic organized and easy to extend.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 21 or later
- Apache Maven

### Clone the Repository

```bash
git clone https://github.com/Knovengel-Nova/FileExplorerCLI.git

cd FileExplorerCLI
```

### Build the Project

```bash
mvn clean package
```

### Run the Application

Run the application using Maven-compiled classes:

```bash
java -cp target/classes com.amasp.Main
```

You can also provide a directory path:

```bash
java -cp target/classes com.amasp.Main /path/to/directory
```

## Usage

The application accepts a directory path and optional configuration arguments.

### Syntax

```bash
java -cp target/classes com.amasp.Main [directory] [options]
```

### Available Arguments

| Argument               | Description                                | Default  |
| ---------------------- | ------------------------------------------ | -------- |
| `directory`            | Directory whose contents should be listed. | `.`      |
| `--filter=<extension>` | Filter entries by extension.               | Disabled |
| `--sort=<type>`        | Specify the sorting strategy.              | `NAME`   |
| `--reverse=<boolean>`  | Parse reverse-order configuration.         | `false`  |

### Examples

**1. List the current directory**

```bash
java -cp target/classes com.amasp.Main
```

**2. List a specific directory**

```bash
java -cp target/classes com.amasp.Main ~/Documents
```

**3. Filter Java files**

```bash
java -cp target/classes com.amasp.Main ~/Projects --filter=.java
```

**4. Sort entries alphabetically**

```bash
java -cp target/classes com.amasp.Main ~/Documents --sort=NAME
```

**5. Disable sorting**

```bash
java -cp target/classes com.amasp.Main ~/Documents --sort=NONE
```

**6. Combine multiple arguments**

```bash
java -cp target/classes com.amasp.Main ~/Projects --filter=.java --sort=NAME
```

## Design Principles

The project is structured around a few fundamental software engineering principles:

- **Separation of Concerns:** Filesystem operations, filtering, sorting, argument parsing, and formatting are handled independently.
- **Single Responsibility:** Each component has a focused responsibility.
- **Modularity:** Individual components can be modified or extended without unnecessarily affecting the rest of the application.
- **Maintainability:** The application is organized to accommodate additional functionality as the project evolves.

## Current Scope

The current implementation supports:

- Non-recursive directory listing.
- Extension-based filtering.
- Alphabetical sorting by name.
- Command-line configuration.
- Text-based terminal output.

Some parsed configuration options, such as reverse ordering, are not yet connected to the execution pipeline.

## Future Improvements

Potential enhancements include:

- [ ] Sorting by file size.
- [ ] Sorting by last modified timestamp.
- [ ] Reverse sorting.
- [ ] Filtering by file size.
- [ ] Case-insensitive extension filtering.
- [ ] Recursive directory traversal.
- [ ] Better formatted terminal output.
- [ ] File metadata display (size, type, permissions, timestamps).
- [ ] Improved command-line validation and error handling.
- [ ] Unit testing for individual components.

---

**~Knov**
