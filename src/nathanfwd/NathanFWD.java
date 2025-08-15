package nathanfwd;

import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class NathanFWD {
    public static void main(String[] args) throws IOException {
        String filename;
        String friendName;
        int numFriend;
        
        Scanner scan = new Scanner(System.in);

        // Ask how many friends
        System.out.print("How many friends do you have? : ");
        numFriend = scan.nextInt();
        scan.nextLine(); // clear newline

        // Ask file name
        System.out.print("Enter file name: ");
        filename = scan.nextLine();

        // Write data to file
        FileWriter fwriter = new FileWriter(filename);
        PrintWriter outputFile = new PrintWriter(fwriter);

        for (int i = 1; i <= numFriend; i++) {
            System.out.print("Enter the name of Friend " + i + ": ");
            friendName = scan.nextLine();
            outputFile.println(friendName);
        }

        outputFile.close();
        System.out.println("\nData written to the file.\n");

        // Read data back from file
        System.out.println("--- Reading from file ---");
        FileReader fr = new FileReader(filename);
        BufferedReader br = new BufferedReader(fr);

        String line;
        int count = 1;
        while ((line = br.readLine()) != null) {
            System.out.println("Friend " + count + ": " + line);
            count++;
        }

        br.close();
        scan.close();
    }
}
