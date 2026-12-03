import java.io.File;
import java.io.IOException;

public class Delete_file_after_Creating{
    public static void main(String[] args) throws IOException {
        File gy=new File("hello.txt");
        System.out.println(gy.exists());
       if(gy.delete()){
           System.out.println("This file delete:"+gy.getName());
       }else{
           System.out.println("File alrady deleted.");
       }
    }
}
