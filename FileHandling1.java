

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileHandling1 {
    public static void main(String[] hello){

        //writing data
        String data="I love India. ";

        try {
            FileOutputStream myFile = new FileOutputStream("First.txt");
            byte[] byteData = data.getBytes();
            myFile.write(byteData);
            myFile.close();
        }catch (IOException ex){
            System.out.println(ex);
        }

        //reading data

        try {
            FileInputStream fis = new FileInputStream("First.txt");
            int i = 0;
            while ((i = fis.read()) != -1) {
                System.out.print((char) i);
            }
            fis.close();
        }catch(IOException x){
            System.out.println(x);
        }
    }
}
