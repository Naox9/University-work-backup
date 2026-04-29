#include <stdio.h>
#include <math.h>

// Ejercicio: Define el prototipo de la función newton_raphson.
// Fíjate en que esta función toma otras funciones
// como argumentos.
double newton_raphson();

// Ejercicio: Define el prototipo de la función derivada.
// ¡Ojo! El primer argumento es otra función.
double derivada();
double derivada();
double f(double);





// Ejercicio: Define un array de doubles de forma dinámica
// para guardar los coeficientes del polinomio.
int main() {
    double x0 = 1.0;       // Semilla o punto inicial
    double h = 1e-8;       // Paso óptimo para el límite central
    double tol = 1e-10;    // Tolerancia para la convergencia
    int max_iter = 100;    // Num máximo iteraciones

    // Llama a la función que define el polinomio
    // definir_funcion();

    double root = newton_raphson(f, derivada, x0, h, tol, max_iter);
 
    if (!isnan(root)) {
        printf("Raíz encontrada: x = %.10f\n", root);
        printf("f(x) = %.10e\n", f(root)); // Debería ser cercano a 0
    }

    return 0;
}


// Ejercicio: Implementa función para definir grado y guardar 
// coeficientes del polinomio en un puntero definido en main.

// Ejercicio: Comprueba que el grado del polinomio esté 
// entre 2 y 10. Si no es así, lanza un mensaje de error
// en la configuración y termina el programa.
void definir_funcion(){
    
}


// Ejercicio: Define la función, polinomio, que 
// evalúa el polinomio en un punto x mediante 
// los coeficientes definidos por el usuario.
double polinomio(double x, double *coefs) {

}

// Ejemplo de función f(x) definida a mano
double f(double x) {
    return x * x - 4.0; // f(x) = x² - 4
}


// Calcula f'(x) usando la diferencia central
double derivada(double (*func)(double), double x, double h) {
    // func: puntero a la función f(x)
    // x: punto donde se calcula la derivada
    // h: paso del límite (un valor pequeño)
    return (func(x + h) - func(x - h)) / (2.0 * h);
}


// Método de Newton-Raphson para encontrar x t.q. f(x) = 0
// Parámetros:
//   func: f(x)
//   deriv_func: f'(x) (derivada de func)
//   x0: semilla o punto de partida
//   h: paso
//   tol: límite de tolerancia en el error de
//        convergencia (para si |f(x)| < tol)
//   max_iter: máximo número de iteraciones 
//             (evita bucles infinitos)
double newton_raphson(
    double (*func)(double),
    double (*deriv_func)(double (*)(double), double, double), 
    double x0, double h, double tol, int max_iter) {

    double x = x0;
    for (int iter = 0; iter < max_iter; ++iter) {
        double fx = func(x);
        // Tenemos convergencia?
        if (fabs(fx) < tol) {
            return x; // Raíz encontrada
        }
        // Calcula derivada en punto x
        double fpx = deriv_func(func, x, h);
        // Evitar división por cero
        if (fabs(fpx) < 1e-12) {
            printf("Advertencia: Derivada próxima a cero en x = %f. El método podría fallar.\n", x);
            return NAN; // Not a number (error)
        }
        // Actualizar x con la fórmula de Newton-Raphson
        x = x - fx / fpx;
    }
    printf("Advertencia: Número máximo de iteraciones (%d) alcanzado sin convergencia.\n", max_iter);
    return NAN;
}


// Ejercicio: Define una función de sobrecarga para 
// la derivada que use los coeficientes del polinomio
// para calcular la derivada en lugar del límite central.
double derivada(){

}