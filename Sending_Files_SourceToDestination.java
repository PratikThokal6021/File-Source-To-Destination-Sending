package byteStream;
import java.io.*;
import java.util.Scanner;

public class Sending_Files_SourceToDestination {
    static void main() throws IOException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter file name or path");
        String source=sc.nextLine();
        File f=new File(source);

        if(f.exists()) {
            System.out.print("enter destination of the file :");
            String destination = sc.nextLine();
            FileInputStream fis = new FileInputStream(source);
            FileOutputStream fos = new FileOutputStream(destination);

            int b;   //store all bits one by one in the variable.
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }
            System.out.println("file copied successfully");

            fis.close();
            fos.close();
        }
        else
        {
            System.out.println("file not found");
        }
sc.close();
    }
}
