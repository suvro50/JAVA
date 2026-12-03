import java.io.*;

public class InputTxt_to_OutputTxt {
    public static void main(String[] args){

        try{
            FileReader reader=new FileReader("src/input.Count_onlyNumber_from_inputFile");
            BufferedReader bfr=new BufferedReader(reader);

            FileWriter writer=new FileWriter("src/output.Count_onlyNumber_from_inputFile");
            BufferedWriter bufferedWriter=new BufferedWriter(writer);
            String s;
            while((s=bfr.readLine()) !=null){
               for(int i=0;i<s.length();i++){
                   if(i=='a' ||s.length()=='e' ||s.length()=='i' ||s.length()=='o' ||
                           s.length()=='u'){
                       bufferedWriter.write(s);
                       bufferedWriter.newLine();
                   }
               }

            }
            bufferedWriter.close();
            bfr.close();
            reader.close();
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
    }
}
