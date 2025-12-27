package MultiThread;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class Server {

    public Consumer<Socket> getConsumer() {
        return clientSocket -> {
            try (
                    PrintWriter toClient =
                            new PrintWriter(clientSocket.getOutputStream(), true)
            ) {
                toClient.println("Hello from the server!");
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                try {
                    clientSocket.close();
                } catch (IOException ignored) {}
            }
        };
    }

    public static void main(String[] args) {
        int port = 8010;
        Server server = new Server();
        Consumer<Socket> consumer = server.getConsumer();

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started on port: " + port);

            ExecutorService pool = Executors.newFixedThreadPool(20);

            while (true) {
                Socket socket = serverSocket.accept();
                pool.execute(() -> consumer.accept(socket));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}