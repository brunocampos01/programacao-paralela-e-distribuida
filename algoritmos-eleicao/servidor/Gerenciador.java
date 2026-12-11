package servidor;

import java.io.Serializable;
import java.util.Timer;
import java.util.TimerTask;

public class Gerenciador implements Serializable {

    private static final long serialVersionUID = 7757529236684909222L;
    private final Eleicao eleicao;
    private final ListaProcessos listaProcessos;
    private final transient Timer timerEliminarProcesso;
    private final transient Timer timerConsultarCoordenador;
    private final transient Timer timerConsultarNovoProcesso;
    private final transient Timer timerDesativarCoordenador;
    private final Buffer bufferCompartilhado;

    public Gerenciador() {
        super();
        eleicao = new Eleicao();
        listaProcessos = new ListaProcessos();
        timerConsultarCoordenador = new Timer();
        timerConsultarNovoProcesso = new Timer();
        timerEliminarProcesso = new Timer();
        timerDesativarCoordenador = new Timer();
        bufferCompartilhado = new Buffer();
    }

    public void criar() {
        Processo coordenador = new Processo();
        coordenador.setPidId(Processo.getIID());
        eleicao.setCoordenador(coordenador);
        listaProcessos.add(coordenador);
        System.out.println("Processo coordenador eleito: " + coordenador);
    }

    public void inicializar() {
        // fixed rate é relativo ao tempo da primeira tarefa, ou seja, vai executar a cada 2 segundos
        // independente das tarefas subsequentes
        timerConsultarCoordenador.scheduleAtFixedRate(new ConsultarCoordenador(), 0, 2000);
        timerConsultarNovoProcesso.scheduleAtFixedRate(new NovoProcesso(), 0, 3000);
        timerEliminarProcesso.scheduleAtFixedRate(new EliminarProcesso(), 0, 5000);

        // em 10 segundos inicia a tarefa para desativar coordenador
        timerDesativarCoordenador.schedule(new DesativarCoordenador(), 10000, 10000);
    }

    public void encerrar() {
        try {
            Thread.sleep(20000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        timerDesativarCoordenador.cancel();
        timerConsultarCoordenador.cancel();
        timerConsultarNovoProcesso.cancel();
        timerEliminarProcesso.cancel();

        // interrompe produtores/consumidores que ainda estão esperando no buffer
        // (o coordenador inicial não tem Thread associada)
        for (Processo processo : listaProcessos.findAll()) {
            Thread t = processo.getT();
            if (t != null)
                t.interrupt();
        }
    }

    private class ConsultarCoordenador extends TimerTask {

        @Override
        public void run() {
            if (listaProcessos.isEmpty())
                return;
            int position = Randomize.random(listaProcessos.size()); // pega um processo randomicamente
            Processo processo = listaProcessos.get(position);
            Processo coordenador = eleicao.getCoordenador();
            // se o processo não é o coordenador, este informa quem é o coordenador
            if (processo != null && !processo.equals(coordenador))
                eleicao.notificar();
            System.out.println(listaProcessos);
            // caso não se tenha um coordenador, elege o último da lista de processos
            if (coordenador == null)
                eleicao.eleger(listaProcessos);
        }
    }

    private class NovoProcesso extends TimerTask {

        @Override
        public void run() {
            Processo processo = new Processo();
            int pid = Processo.getIID();
            processo.setPidId(pid);

            // cria processos com ID par ou ímpar para diferenciar produtores / consumidores
            Thread t;
            if (pid % 2 == 0) {
                t = new Produtor(pid, bufferCompartilhado, 2);
            } else {
                t = new Consumidor(pid, bufferCompartilhado, 2);
            }
            t.setDaemon(true);

            processo.setT(t); // seta a Thread criada no processo e adiciona o processo na lista
            listaProcessos.add(processo);

            t.start(); // inicia a Thread criada

            System.out.println("Criando Novo Processo: " + processo);
        }
    }

    private class EliminarProcesso extends TimerTask {

        @Override
        public void run() {
            if (listaProcessos.isEmpty())
                return;
            // elimina um processo da lista de forma randômica
            int position = Randomize.random(listaProcessos.size());
            Processo coordenador = eleicao.getCoordenador();
            Processo eliminado = listaProcessos.get(position);
            if (eliminado != null && coordenador != null && !coordenador.equals(eliminado))
                listaProcessos.remove(eliminado);
        }
    }

    private class DesativarCoordenador extends TimerTask {

        @Override
        public void run() {
            Processo coordenador = eleicao.getCoordenador();
            if (coordenador == null)
                return;
            System.out.println("Desativando Coordenador:" + coordenador);
            listaProcessos.remove(coordenador);
            eleicao.remover();
        }
    }
}
