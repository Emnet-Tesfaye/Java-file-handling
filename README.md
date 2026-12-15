# Java File Handling: Write and Read a Text File

A small Java program that **writes text into a file** and then **reads the same text back** in the same program.

This was a quiz task: *"Write a complete Java program which writes a text and reads it in the same program."*

## What the Program Does

1. Creates a file called `myfile.txt` and writes a line of text into it.
2. Opens the same file and reads it one character at a time.
3. Prints the text on the console.

## Requirements

- Java JDK 11 or newer (tested with Java 21)

## How to Run

Open a terminal in the project folder and run:

```bash
javac FileExample.java
java FileExample
```

With Java 11 or newer you can also run the source file directly:

```bash
java FileExample.java
```

## Expected Output

```
Step 1: Text written to myfile.txt
Step 2: Reading from myfile.txt
Hello Java File Handling!
```

After running, a new file `myfile.txt` appears in the same folder with the text inside.

## How the Code Works

| Part | What it does |
|------|--------------|
| `FileWriter` | Opens (or creates) the file so we can write text into it |
| `FileReader` | Opens the file so we can read characters from it |
| `fr.read()` | Reads one character and returns it as an `int`. It returns `-1` at the end of the file |
| `(char) c` | Changes the `int` back into a character so it prints as text |
| `try-with-resources` | Closes the file automatically when the block ends, even if an error happens |
| `IOException` | The error Java throws when something goes wrong with a file |

### Step 1: Write

```java
try (FileWriter fw = new FileWriter(fileName)) {
    fw.write("Hello Java File Handling!");
}
```

### Step 2: Read

```java
try (FileReader fr = new FileReader(fileName)) {
    int c;
    while ((c = fr.read()) != -1) {
        System.out.print((char) c);
    }
}
```

The loop keeps reading one character at a time. When `read()` returns `-1`, the file has ended and the loop stops.

## Improvements Over the First Version

- **`try-with-resources`** instead of calling `close()` by hand. The file always closes, even when an error happens.
- **Error handling with `try-catch`** instead of `throws IOException`, so the program prints a clear error message if something fails.
- **`fileName` variable** so the file name is written only once.
- **Messages on the console** that show which step the program is on.

## Note: Buffered Classes

`BufferedReader` and `BufferedWriter` are not needed for this small program. They are faster for big files and give us `readLine()` to read a whole line at once, so they are a good next step to learn.

## Project Files

```
.
├── FileExample.java   # the program
├── myfile.txt         # created when the program runs
└── README.md          # this file

## Group Members

- Emnet Tesfaye
- Eman Abdilhadi
- Hikma Abdela