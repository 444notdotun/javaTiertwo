package Stream.input;

import java.io.FileInputStream;

public class CustomFileInputReader {

    public static byte[] fileInputReader(String fileLocation)  {
        try(FileInputStream fileInputStream = new FileInputStream(fileLocation)){
            return fileInputStream.readAllBytes();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
