# Programação Paralela e Distribuída

![License](https://img.shields.io/badge/Code%20License-MIT-blue.svg)
![java](https://img.shields.io/badge/UFSC-Programa%C3%A7%C3%A3o%20Paralela%20e%20Distribu%C3%ADda-blue.svg)

![CI](https://github.com/brunocampos01/programacao-paralela-e-distribuida/actions/workflows/ci.yml/badge.svg)

Aulas e exercícios das matérias Programação Paralela e Distribuída (INE5645) e Computação Distribuída (INE5625).

## Requirements
| Requisite      | Version  | Usado em |
|----------------|----------|----------|
| Java (JDK)     | 1.8+     | Threads, Socket, Algoritmos de eleição, Hadoop |
| Maven          | 3.x      | Hadoop WordCount |
| Apache Hadoop  | 3.3.0    | Hadoop WordCount |
| GCC + pthreads | any      | Threads em C |
| OpenCL         | 1.2+     | Lab 2 (OpenCL) |

### Trabalhos
1. Threads (Produtor-Consumidor): [Java](trabalho01_threads/java/) · [C / pthreads](trabalho01_threads/c/)
2. [OpenCL: subtração de arrays na GPU](trabalho02_openMP/)
3. [Processamento distribuído (Hadoop WordCount)](trabalho03_hadoop/wordcount/)
4. [Socket: envio e recebimento de mensagens](trabalho04_socket/)

### Trabalho Prático - Computação Distribuída
- [Algoritmos de Eleição](algoritmos-eleicao/) (como compilar e executar)
  - [Token Ring](algoritmos-eleicao/tokenring/)
  - [Servidor (eleição de coordenador)](algoritmos-eleicao/servidor/)
  - [Multicast (relógio de Lamport)](algoritmos-eleicao/multicast/)

### Material de apoio
- [Introdução ao OpenMP](openmp/introducao_ao_openMP.pdf)
- [Programação em memória partilhada: OpenCL](<openmp/Programação em memória partilhada openCL.pdf>)
- [Exercício 03: conceitos de OpenCL](openmp/exercicio_03-Conceitos_openCL.pdf)

### Hadoop WordCount
```bash
cd trabalho03_hadoop/wordcount
mvn package
hadoop jar target/wordcount-1.0-SNAPSHOT.jar input output
```

----------------|----------|
| Java           | 1.8      |
| CUDA           | 11.0     |
| OPENMP         | 5.0      |
| Apache Hadoop  | 3.3.0    |

### Trabalhos
1. [Threads (Produtor-Consumidor)](trabalho01_threads/)
2. [OpenMP](trabalho02_openMP/)
3. [Processamento distribuído (Hadoop)](trabalho03_hadoop/wordcount)
4. [Socket: envio e recebimento de mensagens](trabalho04_socket/)


### Trabalho Prático - Computação Distribuida
- Algoritmos de Eleição
  - [Token Ring](algotimos-eleicao/)
  - [Servidor](algotimos-eleicao/)
  - [Multicast](algotimos-eleicao/)

---

<p  align="left">
    <br/>
	<a href="mailto:brunocampos01@gmail.com" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/email.png" width="30">
	</a>
	<a href="https://stackoverflow.com/users/8329698/bruno-campos" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/stackoverflow.png" width="30">
	</a>
	<a href="https://www.linkedin.com/in/brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/linkedin.png" width="30">
	</a>
	<a href="https://github.com/brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/github.png" width="30"></a>
	<a href="https://medium.com/@brunocampos01" target="_blank"><img src="https://github.com/brunocampos01/brunocampos01/blob/main/images/medium.png" width="30">
	</a>
    <a rel="license" href="http://creativecommons.org/licenses/by-sa/4.0/"><img alt="Creative Commons License" style="border-width:0" src="https://i.creativecommons.org/l/by-sa/4.0/88x31.png" align="right" />
    </a>
    <br/>
</p>

