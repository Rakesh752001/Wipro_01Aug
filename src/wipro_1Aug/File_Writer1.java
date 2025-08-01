package wipro_1Aug;

import java.io.FileWriter;
import java.io.IOException;

    public class File_Writer1 {
        public static void main(String[] args) throws IOException {
            FileWriter writer = new FileWriter("C:\\Users\\Lenovo\\Documents\\Myfile.txt");

            writer.write("Java is fun.\n");
            writer.write("This is a test writing to a text file using FileWriter.\n");
            writer.write("Topic: File handling and performance practice.\n");

            writer.close();
            System.out.println("Data written to file successfully.");
        }
    }
