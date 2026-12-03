import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
public class bufferWriter {
    public static void main(String[] args) {

        try {
            FileWriter write = new FileWriter("src/input.Count_onlyNumber_from_inputFile");
            BufferedWriter bfr = new BufferedWriter(write);
            bfr.write("Hello Google\nHello");
            bfr.close();
            write.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}
