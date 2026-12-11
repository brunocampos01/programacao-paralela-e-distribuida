import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

/**
 * Servidor TCP que aceita um cliente e imprime as mensagens recebidas.
 */
public class Server {
    public static void main(String[] args) throws IOException {

        int port = 12345;
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Port: " + port + " open");

            try (Socket client = server.accept();
                 Scanner input = new Scanner(client.getInputStream(), "UTF-8")) {
                System.out.println("Nova conexão com o cliente " + client.getInetAddress().getHostAddress());

                while (input.hasNextLine()) {
                    System.out.println(input.nextLine());
                }
            }
        }
    }
}
