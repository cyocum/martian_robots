package cyocum.martian_robots.runtime;

import cyocum.martian_robots.models.Mars;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Main {
   static void main(String... args) throws IOException {
       if(args.length == 0) {
           IO.println("Main <file-path>");
           return;
       }

       List<String> lines = Files.readAllLines(Path.of(args[0]));

       String firstLine = lines.getFirst();
       List<String> coords = Arrays.asList(firstLine.split(" "));
       lines.removeFirst();

       Runtime runtime = new Runtime(coords);
       runtime.executeSim(lines);
   }
}
