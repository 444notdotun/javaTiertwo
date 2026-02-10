import example.CustomFileWriter;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class CustomFileWriterTest {

    @Test
    void testCanWriteToFile() throws IOException {
        String fileLocation ="/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/example";
        String fileName = "test.json";
        Path locationPath = Path.of(fileLocation, fileName);
        String json = """
                {"name":"Zeus",
                "age":100000,
                "country":"greece"
                }
                """;
        CustomFileWriter.writeJsonToFile(locationPath,json);
        assertEquals(json, Files.readString(locationPath));
    }

    @Test
    void testCanReadFromYamlFile() throws IOException {
       String fileName = "test.yaml";
       String fileLocation ="/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/example";
      Path  locationPath = Path.of(fileLocation, fileName);
      String yaml = """
              name: Zeus
              age: 100000
              country: greece
              """;
      CustomFileWriter.writeJsonToFile(locationPath,yaml);
      assertEquals(yaml, Files.readString(locationPath));
    }

    @Test
    void testCanReadFromJsonFile() throws IOException {
        String fileLocation ="/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/example";
        String fileName = "test.json";
        Path locationPath = Path.of(fileLocation, fileName);
        String json = """
                {"name":"Zeus",
                "age":100000,
                "country":"greece"
                }
                """;
        assertEquals(json,CustomFileWriter.ReadJsonFromFile(locationPath));


    }


}