package servidor;

import java.io.Serializable;

public class Eleicao implements Serializable {

    private static final int MAX_TENTATIVAS = 5;
    private static final long serialVersionUID = -8827196002196053276L;
    private int tentativas = 0;
    private Processo coordenador;

    public Eleicao() {
        super();
    }

    public synchronized Processo getCoordenador() {
        return coordenador;
    }

    public synchronized void setCoordenador(Processo coordenador) {
        this.coordenador = coordenador;
    }

    public synchronized void remover() {
        coordenador = null;
    }

    // synchronized: mais de uma Thread não vai conseguir acessar esse trecho ao mesmo tempo
    public synchronized void notificar() {
        if (coordenador == null)
            System.err.println("Coordenador não está respondendo....");
        else
            System.out.println("Coordenador Atual:" + coordenador + " consultado...");
    }

    public synchronized void eleger(ListaProcessos processos) {
        processos.eleicao();
        coordenador = processos.last();
        System.err.println("Novo Coordenador: " + coordenador);
        processos.coordenador(coordenador);
    }

    // retorna true quando o coordenador ficou sem responder por mais de MAX_TENTATIVAS consultas
    public synchronized boolean eleger() {
        if (coordenador == null) {
            tentativas++;
            if (tentativas > MAX_TENTATIVAS) {
                tentativas = 0;
                return true;
            }
        }
        return false;
    }
}
