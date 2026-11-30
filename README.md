# Calculator Project 
Console calculator on Java with history

## Features 
- Basic operations: +, -, *, /, %
- Supporting of float numbers
- History of last 10 operations
- Commands: history, last, clear, help, exit
- Architecture: Every operation has their own class

## Technology 
- Java 21
- Maven
- JUnit 5

## How to Run
git clone [<repo-url>](https://github.com/Taillin/calculator-project.git)

cd calculator-project

mvn compile

mvn exec:java -Dexec.mainClass="com.tailin.calculator.Main"


## Testing 
mvn test
