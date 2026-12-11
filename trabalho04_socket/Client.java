import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Scanner;

/**
 * @author Bruno Campos
 * Para executar este exemplo, execute primeiro o código do Servidor. Depois execute o código do client.
 * No client, digite uma msg. No servidor, visualize que a msg chegou!
 */
public class Client {
    public static void main(String[] args) throws IOException {

        String host = "127.0.0.1";
        int port = 12345;

        try (Socket client = new Socket(host, port);
             Scanner input = new Scanner(System.in);
             PrintStream out = new PrintStream(client.getOutputStream(), true, "UTF-8")) {
            System.out.println("O client: " + client + " se conectou ao servidor!");

            while (input.hasNextLine()) {
                out.println(input.nextLine());
            }
        }
    }
}
