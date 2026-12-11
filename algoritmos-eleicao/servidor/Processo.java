package servidor;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

public class Processo implements Serializable {

    private static final AtomicInteger ID_INCREMENT = new AtomicInteger(0);
    private static final long serialVersionUID = 4462326174062713240L;
    private Integer pidId;
    private Processo proximo;
    private Processo anterior;
    private transient Thread t;

    public Processo() {
        super();
    }

    public Processo(Integer pidId, Processo proximo, Processo anterior) {
        super();
        this.pidId = pidId;
        this.proximo = proximo;
        this.anterior = anterior;
    }

    // gera um novo ID unico; thread-safe porque os timers rodam em threads diferentes
    public static int getIID() {
        return ID_INCREMENT.incrementAndGet();
    }

    public Integer getPidId() {
        return pidId;
    }

    public void setPidId(Integer pidId) {
        this.pidId = pidId;
    }

    public Processo getProximo() {
        return proximo;
    }

    public void setProximo(Processo proximo) {
        this.proximo = proximo;
    }

    public Processo getAnterior() {
        return anterior;
    }

    public void setAnterior(Processo anterior) {
        this.anterior = anterior;
    }

    // vai enviando mensagem de um processo ao próximo processo da fila
    public void mensagem() {
        if (proximo != null)
            System.err.println("[" + this + "] enviando para :[" + proximo + "]");
        else
            System.err.println("[" + this + "] enviando para :[...]");
    }

    // vai enviando mensagem de um processo ao próximo processo da fila sobre a eleição do coordenador
    public void mensagem(Processo processo) {
        if (proximo != null)
            System.err.println("[" + this + "] enviando para :[" + proximo + "], coordenador eleito: [" + processo + "]");
        else
            System.err.println("[" + this + "] enviando para :[...]");
    }

    // a identidade de um processo é o seu pidId (único); os ponteiros da lista mudam e não entram na comparação
    @Override
    public int hashCode() {
        return (pidId == null) ? 0 : pidId.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Processo other = (Processo) obj;
        return pidId == null ? other.pidId == null : pidId.equals(other.pidId);
    }

    @Override
    public String toString() {
        return "Processo [pidId=" + pidId + "]";
    }

    public Thread getT() {
        return t;
    }

    public void setT(Thread t) {
        this.t = t;
    }
}
