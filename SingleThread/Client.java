package SingleThread;

import java.io.*;
import java.net.*;

public class Client {

    public void run() throws IOException {
        int port = 8010;
        String host = "localhost";

        Socket socket = new Socket(host, port);

        PrintWriter toServer =
                new PrintWriter(socket.getOutputStream(), true);
        BufferedReader fromServer =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));

        toServer.println("Hello from Client!");
        System.out.println("Message from Server: " + fromServer.readLine());

        socket.close();
        toServer.close();
        fromServer.close();
    }

    public static void main(String[] args) throws IOException {
        new Client().run();
    }
}
