package SingleThread;

import java.io.*;
import java.net.*;

public class Server {

    public void run() throws IOException {
        int port = 8010;
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server is listening on port " + port);

        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Connection accepted from " + clientSocket.getRemoteSocketAddress());

            PrintWriter toClient =
                    new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader fromClient =
                    new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            System.out.println("Client says: " + fromClient.readLine());
            toClient.println("Welcome to the SingleThread Server!");

            clientSocket.close();
            toClient.close();
            fromClient.close();
        }
    }

    public static void main(String[] args) throws IOException {
        new Server().run();
    }
}
