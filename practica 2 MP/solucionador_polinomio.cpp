#include <iostream>
#include <cmath>

using namespace std;

// VARIABLES GLOBALES
double* coefs = NULL; // Puntero para los coeficientes (Ejer 3)
int grado = 0;        // Grado del polinomio

// PROTOTIPOS
// Versiones generales (Ejer 1 y 2)
double derivada(double (*f)(double), double x, double h);
double newton_raphson(double (*f)(double), double (*df)(double(*)(double), double, double), double x0);

// Versiones SOBRECARGADAS para polinomios (Ejer 7 y 8)
double derivada(double x);
double newton_raphson(double x0);

// Funciones de ayuda
void definir_funcion();
double polinomio(double x);

int main() {
    // 1. Configuramos el polinomio (Ejercicios 4 y 5)
    definir_funcion();

    // 2. Buscamos la raíz usando la versión específica de polinomios (Ejercicio 8)
    double raiz = newton_raphson(1.0); // Empezamos buscando desde x = 1.0

    // 3. Mostramos el resultado
    if (!isnan(raiz)) {
        cout << "\n--- RESULTADO ---" << endl;
        cout << "Raiz encontrada: " << raiz << endl;
        cout << "Valor de P(x) en la raiz: " << polinomio(raiz) << endl;
    } else {
        cout << "\nNo se pudo encontrar una raiz." << endl;
    }

    // 4. Liberamos memoria (Igual que hiciste en la Practica 1)
    delete[] coefs;

    return 0;
}

// Ejercicio 4 y 5: Configuración y validación
void definir_funcion() {
    cout << "Introduce el grado del polinomio (2-10): ";
    cin >> grado;

    if (grado < 2 || grado > 10) {
        cout << "Error: El grado debe estar entre 2 y 10." << endl;
        exit(1); // Cerramos el programa por error
    }

    // Reserva de memoria dinámica (Ejer 3)
    coefs = new double[grado + 1];

    for (int i = 0; i <= grado; i++) {
        cout << "Coeficiente para x^" << i << ": ";
        cin >> coefs[i];
    }
}

// Ejercicio 6: Evaluar el polinomio
double polinomio(double x) {
    double total = 0;
    for (int i = 0; i <= grado; i++) {
        total += coefs[i] * pow(x, i);
    }
    return total;
}

// Ejercicio 2: Derivada general 
double derivada(double (*f)(double), double x, double h) {
    return (f(x + h) - f(x - h)) / (2 * h);
}

// Ejercicio 7: SOBRECARGA de derivada 
double derivada(double x) {
    double total = 0;
    // La derivada de una constante es 0, empezamos en i = 1
    for (int i = 1; i <= grado; i++) {
        total += i * coefs[i] * pow(x, i - 1);
    }
    return total;
}

// Ejercicio 1: Newton-Raphson general 
double newton_raphson(double (*f)(double), double (*df)(double(*)(double), double, double), double x0) {
    double x = x0;
    for (int i = 0; i < 100; i++) {
        double fx = f(x);
        if (abs(fx) < 1e-10) return x; // Si f(x) es casi 0, ya tenemos la raiz
        
        double fpx = df(f, x, 1e-8);
        x = x - fx / fpx; 
    }
    return NAN;
}

// Ejercicio 8: SOBRECARGA de Newton-Raphson para polinomios
double newton_raphson(double x0) {
    double x = x0;
    for (int i = 0; i < 100; i++) {
        double fx = polinomio(x);
        if (abs(fx) < 1e-10) return x;

        double fpx = derivada(x); // Llama a la derivada exacta de Ejer7
        if (abs(fpx) < 1e-12) return NAN; 

        x = x - fx / fpx;
    }
    return NAN;
}