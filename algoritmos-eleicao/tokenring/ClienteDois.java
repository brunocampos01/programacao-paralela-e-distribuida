package tokenring;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;

// Segundo cliente do anel: conecta no ClienteUm (porta 7001) e espera receber o Token
public class ClienteDois {

    public static void main(String[] args) throws IOException {

        try (Socket s = new Socket("localhost", 7000);
             Socket s2 = new Socket("localhost", 7001)) {

            PrintStream out = new PrintStream(s.getOutputStream(), true);
            BufferedReader in2 = new BufferedReader(new InputStreamReader(s2.getInputStream()));
            PrintStream out2 = new PrintStream(s2.getOutputStream(), true);
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            String str;

            System.out.println("Esperando pelo Token");
            // readLine retorna null quando o outro cliente encerra
            while ((str = in2.readLine()) != null) {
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
                    out2.println("Token");
                }
                System.out.println("Esperando pelo Token");
            }
            System.out.println("Anel encerrado.");
        }
    }
}
