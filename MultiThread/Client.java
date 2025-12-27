package MultiThread;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    public Runnable getRunnable() {
        return () -> {
            int port = 8010;
            try {
                InetAddress address = InetAddress.getByName("localhost");
                Socket socket = new Socket(address, port);

                PrintWriter toServer =
                        new PrintWriter(socket.getOutputStream(), true);
                BufferedReader fromServer =
                        new BufferedReader(new InputStreamReader(socket.getInputStream()));

                toServer.println("Hello from Client!");
                String line = fromServer.readLine();
                System.out.println("Message from Server: " + line);

                fromServer.close();
                toServer.close();
                socket.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        };
    }

    public static void main(String[] args) throws InterruptedException {
        Client client = new Client();

        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(client.getRunnable());
            thread.start();
            Thread.sleep(20); // 20 ms delay
        }
    }
}