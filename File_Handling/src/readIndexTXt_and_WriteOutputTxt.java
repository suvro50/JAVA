import java.io.*;
public class readIndexTXt_and_WriteOutputTxt {
    public static void main(String[] args) {
        File fr=new File("src/input.Count_onlyNumber_from_inputFile");
        File fe=new File("src/output.Count_onlyNumber_from_inputFile");

        try{
            FileReader reader=new FileReader(fr);
            BufferedReader bfrReader=new BufferedReader(reader);

            FileWriter write =new FileWriter(fe);
            BufferedWriter bfrWriter=new BufferedWriter(write);

            String line;
            while((line=bfrReader.readLine())!=null){
                bfrWriter.write(line);
                bfrWriter.newLine();
            }
            bfrWriter.close();
            bfrReader.close();

        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
