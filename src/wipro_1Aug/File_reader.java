package wipro_1Aug;

import java.io.FileReader;
import java.io.IOException;

public class File_reader {
    public static void main(String[] args) throws IOException {
        FileReader reader = new FileReader("C:\\Users\\Lenovo\\Documents\\Myfile.txt");
        int ch;
        while((ch=reader.read())!= -1){
            System.out.println((char) ch);
        }

    }
}
