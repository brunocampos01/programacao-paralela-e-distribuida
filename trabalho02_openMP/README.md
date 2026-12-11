# Lab 2: OpenCL

Apesar do nome da pasta, este lab usa **OpenCL** (não OpenMP): o kernel `ArrayDiff`
calcula `c[i] = a[i] - b[i]` no dispositivo (GPU, ou o dispositivo padrão se não houver GPU).

```bash
# Linux (Debian/Ubuntu): sudo apt install opencl-headers ocl-icd-opencl-dev
gcc -Wall lab2-tarefa-pratica.c -o lab2 -lOpenCL && ./lab2

# macOS
clang -Wall lab2-tarefa-pratica.c -o lab2 -framework OpenCL && ./lab2
```
