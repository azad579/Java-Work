import java.io.*;
import java.net.*;
import java.util.*;

public class StudentServer {


    private static HashMap<Integer, String> studentNames = new HashMap<>();
    private static HashMap<Integer, Integer[]> studentMarks = new HashMap<>();

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("✓ Server started on port 5000...");
            System.out.println("📍 Waiting for Students...\n");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("✓ Client connected: " + clientSocket.getInetAddress());

                new Thread(new ClientHandler(clientSocket)).start();
            }

        } catch (IOException e) {
            System.out.println("❌ Server Error: " + e.getMessage());
        }
    }

    static class ClientHandler implements Runnable {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                InputStream inputStream = socket.getInputStream();
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(inputStream));

                String data = reader.readLine();
                System.out.println("\n📨 Data received from client:");
                System.out.println("   Raw Data: " + data);

                // Data parse করো
                String[] parts = data.split("\\|");

                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int math = Integer.parseInt(parts[2]);
                    int english = Integer.parseInt(parts[3]);
                    int science = Integer.parseInt(parts[4]);

                    // ✅ HashMap এ store করো
                    studentNames.put(id, name);
                    Integer[] marks = { math, english, science };
                    studentMarks.put(id, marks);

                    System.out.println("\n✓ Student Added:");
                    System.out.println("   ID: " + id);
                    System.out.println("   Name: " + name);
                    System.out.println("   Math: " + math);
                    System.out.println("   English: " + english);
                    System.out.println("   Science: " + science);

                    // Confirmation পাঠাও
                    OutputStream outputStream = socket.getOutputStream();
                    PrintWriter writer = new PrintWriter(
                            new OutputStreamWriter(outputStream), true);
                    writer.println("✓ Data received and stored successfully!");
                    writer.flush();

                } else {
                    System.out.println("❌ Invalid data format!");
                }

                socket.close();
                System.out.println("✓ Client disconnected\n");

            } catch (IOException e) {
                System.out.println("❌ Client Handler Error: " + e.getMessage());
            }
        }
    }
}