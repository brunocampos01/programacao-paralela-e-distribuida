package tokenring;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

// Servidor que recebe os dados enviados pelos clientes que possuem o Token
public class Servidor implements Runnable {

    private final Socket socket;

    public Servidor(Socket newSocket) {
        this.socket = newSocket;
    }

    public static void main(String[] args) throws IOException {
        try (ServerSocket ss = new ServerSocket(7000)) {
            System.out.println("Servidor Iniciado");

            while (true) {
                Socket s = ss.accept();
                new Thread(new Servidor(s)).start(); // uma Thread por cliente conectado
            }
        }
    }

    @Override
    public void run() {
        try (Socket s = socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
            String linha;
            // readLine retorna null quando o cliente fecha a conexão
            while ((linha = in.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e) {
            System.err.println("Conexão encerrada: " + e.getMessage());
        }
    }
}
