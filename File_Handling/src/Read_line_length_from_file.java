import java.io.*;

public class Read_line_length_from_file {
    public static void main(String[] args) {
        File input=new File("src/input.txt");
        File output=new File("src/output.txt");

        try{
            FileReader read=new FileReader(input);
            BufferedReader bfr_read=new BufferedReader(read);

            FileWriter write=new FileWriter(output);
            BufferedWriter bfr_write=new BufferedWriter(write);

            String line;
            while((line= bfr_read.readLine())!=null){
                bfr_write.write(String.valueOf(line.length()));
                bfr_write.newLine();
            }
            bfr_read.close();
            bfr_write.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
