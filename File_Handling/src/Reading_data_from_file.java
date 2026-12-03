import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
import java.io.IOException;

public class Reading_data_from_file{
    public static void main(String[] args) throws IOException{
        File myfile=new File("this.Count_onlyNumber_from_inputFile");
        System.out.println(myfile.exists());
        try{
            Scanner sc=new Scanner(myfile);
            while(sc.hasNextLine()){
                String line=sc.nextLine();
                System.out.println(line);
            }
            sc.close();
        }catch (FileNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
}
