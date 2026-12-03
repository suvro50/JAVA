import java.io.*;

public class Count_onlyNumber_from_inputFile {
    public static void main(String[] args) {
            File input=new File("src/input.txt");
            File output=new File("src/output.txt");

            try{
                BufferedReader bfr_read=new BufferedReader(new FileReader(input));
                BufferedWriter bfr_write=new BufferedWriter(new FileWriter(output));

                String line;
                while((line= bfr_read.readLine())!=null){
                    String number=line.replaceAll("[^0-9]","");   //read only number
                    // String number=line.replaceAll("[0-9]","");  //read only charactor

                   if(!number.isEmpty()){
                       bfr_write.write(number);
                       bfr_write.newLine();
                   }
                }
                bfr_read.close();
                bfr_write.close();
            }catch (IOException e){
                System.out.println(e.getMessage());
            }
        }
    }

