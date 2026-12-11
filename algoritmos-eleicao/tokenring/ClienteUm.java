package tokenring;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;

// Primeiro cliente do anel: começa com o Token e aguarda o ClienteDois conectar na porta 7001
public class ClienteUm {

    public static void main(String[] args) throws IOException {

        try (Socket s = new Socket("localhost", 7000);
             ServerSocket ss = new ServerSocket(7001);
             Socket s1 = ss.accept()) {

            PrintStream out = new PrintStream(s.getOutputStream(), true);
            BufferedReader in1 = new BufferedReader(new InputStreamReader(s1.getInputStream()));
            PrintStream out1 = new PrintStream(s1.getOutputStream(), true);
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String str = "Token";

            while (str != null) {
                if (str.equalsIgnoreCase("Token")) {
                    System.out.println("Você quer enviar algum dado?");
                    System.out.println("Digite Sim ou Nao");
                    String resposta = br.readLine();
                    if (resposta == null)
                        break; // entrada padrão encerrada: sai do anel

                    if (resposta.equalsIgnoreCase("Sim")) {
                        System.out.println("Digite algum dado");
                        String dado = br.readLine();
                        if (dado != null)
                            out.println(dado);
                    }
                    out1.println("Token");
                }
                System.out.println("Esperando pelo Token");
                str = in1.readLine(); // null quando o outro cliente encerra
            }
            System.out.println("Anel encerrado.");
        }
    }
}
