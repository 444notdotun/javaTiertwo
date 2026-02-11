package Stream.input;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CustomDataInputReader {
    static void main() throws IOException {
        IO.println("hey type a thing");
        DataInputStream dataInputStream = new DataInputStream(System.in);
        byte[] data = dataInputStream.readNBytes(5);
        System.out.println(new String(data));
    }


    public static byte[] ReadFromFileLocation(String fileLocation) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(fileLocation);
        System.setIn(fileInputStream);
        DataInputStream dataInputStream = new DataInputStream(System.in);
        return dataInputStream.readAllBytes();
    }
}
