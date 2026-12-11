package multicast;

public class Packet {
    private final Object mensagem;
    //Processo receptor
    private final int processoId;
    //Tempo de retorno do processo remetente.
    private final int time;

    public Packet(Object mensagem, int processId, int time) {
        this.mensagem = mensagem;
        this.processoId = processId;
        this.time = time;
    }

    public Object getMensagem() {
        return mensagem;
    }

    //Processo receptor
    public int getProcessoId() {
        return processoId;
    }

    //Tempo de retorno do processo remetente.
    public int getTime() {
        return time;
    }

    @Override
    public String toString() {
        return String.format("Pacote [mensagem=%s, recebendo processoId=%s, tempo de retorno time=%s]", mensagem, processoId, time);
    }
}
