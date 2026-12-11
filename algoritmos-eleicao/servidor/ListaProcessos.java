package servidor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ListaProcessos implements Serializable {

    private static final long serialVersionUID = -4985182969269446996L;
    private Processo primeiro;
    private Processo ultimo;

    public ListaProcessos() {
        super();
    }

    public ListaProcessos(Processo primeiro, Processo ultimo) {
        super();
        this.primeiro = primeiro;
        this.ultimo = ultimo;
    }

    public synchronized Processo getPrimeiro() {
        return primeiro;
    }

    public synchronized void setPrimeiro(Processo primeiro) {
        this.primeiro = primeiro;
    }

    public synchronized Processo getUltimo() {
        return ultimo;
    }

    public synchronized void setUltimo(Processo ultimo) {
        this.ultimo = ultimo;
    }

    public synchronized void add(Processo processo) {
        // o novo processo passa a ser o último, então não aponta para ninguém
        processo.setProximo(null);
        if (ultimo == null) {
            primeiro = processo;
            processo.setAnterior(null);
        } else {
            ultimo.setProximo(processo);
            processo.setAnterior(ultimo);
        }
        ultimo = processo;
    }

    public synchronized Processo findById(Integer pidID) throws Exception {
        Processo aux = primeiro;
        while (aux != null) {
            if (aux.getPidId().equals(pidID))
                return aux;
            aux = aux.getProximo();
        }
        throw new Exception("Registro não encontrado.");
    }

    public synchronized List<Processo> findAll() {
        Processo aux = primeiro;
        List<Processo> processos = new ArrayList<Processo>();
        while (aux != null) {
            processos.add(aux);
            aux = aux.getProximo();
        }
        return processos;
    }

    public synchronized int size() {
        return findAll().size();
    }

    public synchronized boolean isEmpty() {
        return primeiro == null;
    }

    public synchronized Processo get(int position) {
        List<Processo> processos = findAll();
        return position >= 0 && position < processos.size() ? processos.get(position) : null;
    }

    public synchronized void remove(int position) {
        List<Processo> processos = findAll();
        if (position < 0 || position >= processos.size())
            return;
        System.out.println("Removendo processo:" + processos.get(position));
        processos.remove(position);
        reconstruir(processos);
    }

    public synchronized void remove(Processo processo) {
        if (processo == null)
            return;
        List<Processo> processos = findAll();
        System.out.println("Removendo processo:" + processo);
        processos.remove(processo);
        reconstruir(processos);
    }

    public synchronized Processo first() {
        return primeiro;
    }

    public synchronized Processo last() {
        return ultimo;
    }

    // ordena a lista pelo pidId
    public synchronized void order() {
        List<Processo> processos = findAll();
        processos.sort(new Comparacao());
        reconstruir(processos);
    }

    // varre até chegar no último processo da fila, que será o coordenador
    public synchronized void eleicao() {
        Processo aux = primeiro;
        List<Integer> pidIDs = new ArrayList<Integer>();
        while (aux != null) {
            pidIDs.add(aux.getPidId());
            System.out.println("PidID:" + pidIDs.toString());
            aux.mensagem();
            aux = aux.getProximo();
        }
    }

    public synchronized void coordenador(Processo coordenador) {
        Processo aux = primeiro;
        while (aux != null) {
            aux.mensagem(coordenador);
            aux = aux.getProximo();
        }
    }

    private void reconstruir(List<Processo> processos) {
        primeiro = null;
        ultimo = null;
        for (Processo p : processos)
            add(p);
    }

    @Override
    public synchronized int hashCode() {
        return findAll().hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        ListaProcessos other = (ListaProcessos) obj;
        return findAll().equals(other.findAll());
    }

    @Override
    public synchronized String toString() {
        return findAll().toString();
    }
}
