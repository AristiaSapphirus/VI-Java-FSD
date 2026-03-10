import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class BytesWritten {
    public static void main(String[] args) {
        String fileName = "data.bin";
        int bytesWritten = 0;

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(fileName))) {
            dos.writeUTF("Hello World");
            bytesWritten += "Hello World".getBytes().length + 2; // UTF adds 2 bytes for length
            dos.writeInt(123);
            bytesWritten += Integer.BYTES;

            System.out.println("Number of bytes written: " + bytesWritten);
        } catch (IOException e) {
            System.err.println("Error writing data: " + e.getMessage());
        }
    }
}
