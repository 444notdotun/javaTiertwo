package Stream.input;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class CustomObjectInputReader {
    public static String objectInputReader(String fileLocation) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(fileLocation);
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
        return new String(objectInputStream.readAllBytes());
    }
}
