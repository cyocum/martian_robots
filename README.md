# Martian Robots

# Compiling

This project requires JDK 25 and this must be installed and setup by the user prior to attempting to run this project. To compile this run the following in the project directory:

```
./gradelw build
```

# Tests

To run the tests:

```
./gradlew test
```

# Run

The program takes a single file path which has the commands for the robot(s) withing it.  The program will only accept one file at a time.

To run the program, the easiest way to do this to build the jar file first:

```
./gradlew jar
```

then run the jar file, for instance: 

```
java -jar ./build/libs/martian_robots-1.0-SNAPSHOT.jar ./commands.txt
```

There are sample command files in the `martian_robots/src/test/resources` directory.

# Key decisions and trade-offs

A key decision was how to model the world and divide the responsibilities between the objects. I took a bounds checking approach rather than a matrix and store approach.  While this simplified the code, it did make deciding where storing the actual x,y position a bit more tricky. I am not sure that I got the balance correct here but due to time constraints, I put it in the Robot class rather than the Mars class. I am not sure that passing in the smell of lost robots as I had it was entirely in keeping with strict object encapsulation and division of concerns.

With a bit more time, I would have put in more testing, especially around the Main and Runtime classes.  Also, I would have added more file format validation. I would have also probably, at least, toyed with moving some of the position code into the Mars class.