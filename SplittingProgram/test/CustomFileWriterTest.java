import Stream.input.CustomDataInputReader;
import Stream.input.CustomFileInputReader;
import Stream.input.CustomObjectInputReader;
import example.CustomFileWriter;
import org.junit.jupiter.api.Test;
import stream.out.CustomFileOutputStream;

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

    @Test
    void testCanBeReadFromLocation() throws IOException {
        String json = """
                {"name":"Zeus",
                "age":100000,
                "country":"greece"
                }
                """;
        String fileLocation = "/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/example/test.json";
        String result = new String(CustomFileInputReader.fileInputReader(fileLocation));
        assertEquals(json, result);
    }
    @Test
    void testThatDataInputReaderCanReadFromFile() throws IOException {
        String json = """
                {"name":"Zeus",
                "age":100000,
                "country":"greece"
                }
                """;
        String fileLocation = "/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/example/test.json";
        assertEquals(json,new String(CustomDataInputReader.ReadFromFileLocation(fileLocation)));
    }

//    @Test
//    void testThatObjectCanBeRead() throws IOException {
//        String json = """
//                {"name":"Zeus",
//                "age":100000,
//                "country":"greece"
//                }
//                """;
//        String fileLocation = "/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/example/test.json";
//        assertEquals(json, CustomObjectInputReader.objectInputReader(fileLocation));
//    }

    @Test
    void testThatOutputStreamCanWrite(){
       String fileLocation = "/home/notdotun/Desktop/GITHUB/javaTiertwo/SplittingProgram/src/stream/out/test.json";
        String json = """
                {"name":"Zeus",
                "age":100000,
                "country":"greece"
                }
                """;

        CustomFileOutputStream.fileOutputStream(fileLocation,json);
        assertEquals(json,new String(CustomFileInputReader.fileInputReader(fileLocation)));
    }








}

