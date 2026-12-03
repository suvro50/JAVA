import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Write_code_in_File {
    public static void main(String[] args) throws IOException {
        //code to create a new File
       File myfile = new File("Suvro.Count_onlyNumber_from_inputFile");
        //myfile.createNewFile();  //create a new file
        System.out.println(myfile.exists()); //show file exist or not using boolean

        //How to write code in Count_onlyNumber_from_inputFile file
        try{
            FileWriter fw=new FileWriter("Suvro.Count_onlyNumber_from_inputFile");
            fw.write("Hello yes Oop");
            fw.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}