# Algoritmos de Eleição e Exclusão Mútua

Os três exemplos ficam em pacotes Java separados. Compile tudo a partir desta pasta:

```bash
cd algoritmos-eleicao
javac -encoding UTF-8 -d out multicast/*.java servidor/*.java tokenring/*.java
```

## Multicast (relógio lógico de Lamport)
```bash
java -cp out multicast.Multicast <numero_de_processos >= 2> <duracao_em_segundos>
# exemplo
java -cp out multicast.Multicast 3 10
```

## Servidor (eleição de coordenador)
Simulação de 20 segundos: processos produtores/consumidores entram e saem, o coordenador
é desativado e um novo é eleito.
```bash
java -cp out servidor.MainApp
```

## Token Ring
Use três terminais, nesta ordem:
```bash
java -cp out tokenring.Servidor     # terminal 1 (porta 7000)
java -cp out tokenring.ClienteUm    # terminal 2 (começa com o Token, porta 7001)
java -cp out tokenring.ClienteDois  # terminal 3
```
