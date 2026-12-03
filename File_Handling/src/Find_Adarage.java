import com.sun.security.jgss.GSSUtil;

import javax.naming.InvalidNameException;
import java.io.*;

public class Find_Adarage {
    public static void main(String[] args) {
        int sum=0;
        int count=0;
        try{
            FileReader read=new FileReader("src//input.Count_onlyNumber_from_inputFile");
            BufferedReader bfrreader=new BufferedReader(read);

            FileWriter write=new FileWriter("src//output.Count_onlyNumber_from_inputFile");
            BufferedWriter bfrWriter=new BufferedWriter(write);
            String line;
            while((line=bfrreader.readLine())!=null){
               for(int i=0;i<line.length();i++){
                   try{
                       double num=Double.parseDouble(line);
                       sum+=num;
                       count++;

                   }catch (NumberFormatException e){
                       System.out.println(e.getMessage());
                   }
                   if(count==0){
                       System.out.println("No number found");
                   }

               }
                double ave= (double) sum /count;
                bfrWriter.write(String.valueOf(ave));
                bfrWriter.newLine();
            }
            bfrreader.close();
            read.close();
            bfrWriter.close();
            write.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
