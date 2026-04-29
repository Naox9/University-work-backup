// busqueda_condicional.cpp
#include <iostream>
#include <ctime>
using namespace std;

bool busquedaSecuencial(const int *vector, int n, int valor) {
    for (int i = 0; i < n; i++) {
        if (vector[i] == valor)
            return true;
    }
    return false;
}

bool busquedaBinaria(const int *vector, int n, int valor) {
    int inicio = 0, fin = n - 1;
    while (inicio <= fin) {
        int medio = inicio + (fin - inicio) / 2;
        if (vector[medio] == valor)
            return true;
        else if (vector[medio] < valor)
            inicio = medio + 1;
        else
            fin = medio - 1;
    }
    return false;
}

int main(int argc, char *argv[]) {
    if (argc != 3) {
        cerr << "Uso: " << argv[0] << " TAM ALGORITMO" << endl;
        cerr << "ALGORITMO: 0=secuencial, 1=binaria" << endl;
        return 1;
    }

    int n = atoi(argv[1]);
    int algoritmo = atoi(argv[2]);

    int *vector = new int[n];
    for (int i = 0; i < n; i++)
        vector[i] = i;

    int valorBuscar = n / 2;

    double tiempo = 0.0;

    if (algoritmo == 0) {
        clock_t inicio = clock();
        busquedaSecuencial(vector, n, valorBuscar);
        clock_t fin = clock();
        tiempo = (fin - inicio) / (double) CLOCKS_PER_SEC;
    } else if (algoritmo == 1) {
        clock_t inicio = clock();
        busquedaBinaria(vector, n, valorBuscar);
        clock_t fin = clock();
        tiempo = (fin - inicio) / (double) CLOCKS_PER_SEC;
    } else {
        cerr << "Algoritmo inválido. Debe ser 0 o 1." << endl;
        delete[] vector;
        return 1;
    }

    cout << n << "\t" << tiempo << endl;

    delete[] vector;
    return 0;
}

