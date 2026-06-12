import java.io.*;
import java.net.*;
import java.util.Scanner;

public class StudentClient {

    public static void main(String[] args) {
        try {
        
            Scanner scanner = new Scanner(System.in);
            System.out.println("========== STUDENT INFO TRANSFER SYSTEM ==========\n");
            System.out.println("🔍 Connecting to server...");
            Socket socket = new Socket("localhost", 5000);
            System.out.println("✓ Connected to server at localhost:5000\n");
            
        
            OutputStream outputStream = socket.getOutputStream();
            PrintWriter writer = new PrintWriter(
                new OutputStreamWriter(outputStream), true
            );
            System.out.println("===== Enter Student Information =====");
            
            System.out.print("Enter Student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();  €
            
            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Math Marks: ");
            int math = scanner.nextInt();
            
            System.out.print("Enter English Marks: ");
            int english = scanner.nextInt();
            
            System.out.print("Enter Science Marks: ");
            int science = scanner.nextInt();
            
            // Data format করো (ID|Name|Math|English|Science)
            String data = id + "|" + name + "|" + math + "|" + english + "|" + science;
            
            // Server এ পাঠাও
            System.out.println("\n📤 Sending data to server...");
            writer.println(data);
            writer.flush();
            System.out.println("✓ Data sent to server!");
            
            // Server থেকে confirmation receive করো
            InputStream inputStream = socket.getInputStream();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream)
            );
            
            String response = reader.readLine();
            System.out.println("\n📨 Server Response: " + response);
            
            // Connection close করো
            writer.close();
            reader.close();
            socket.close();
            scanner.close();
            
            System.out.println("\n✓ Connection closed");
            System.out.println("========== PROCESS COMPLETED ==========");
            
        } catch (IOException e) {
            System.out.println("❌ Client Error: " + e.getMessage());
        }
    }
}