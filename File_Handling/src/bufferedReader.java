import java.io.File;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedReader;

public class bufferedReader {
    public static void main(String[] args){
        try {
            FileReader read = new FileReader("hello.Count_onlyNumber_from_inputFile");
            BufferedReader bfr = new BufferedReader(read);
            String line;
            while ((line=bfr.readLine()) !=null) {
                System.out.println(line);
            }
            bfr.close();
            read.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}

