#include <iostream>
using namespace std;

int main() {
    int cantidadEnMano;
    cout << "Introduce la cantidad en mano: ";
    cin >> cantidadEnMano;
    if (cantidadEnMano == 0) {
        cout << "Sin stock" << endl;
    }
    else if (cantidadEnMano > 0 && cantidadEnMano < 10) {
        cout << "Pedir de nuevo" << endl;
    }
    else {
        cout << "Cantidad suficiente" << endl;
    }
    return 0;
}