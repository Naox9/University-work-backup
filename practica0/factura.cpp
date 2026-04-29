#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    int numArboles;
    double altura, precioArbol = 0;
    char entrega, plantacion;
    cout << "Numero de arboles: ";
    cin >> numArboles;
    cout << "Altura de los arboles (metros): ";
    cin >> altura;

    // Precio segun altura
    if (altura < 1)
        precioArbol = 39.00;
    else if (altura < 1.5)
        precioArbol = 69.00;
    else if (altura <= 2.5)
        precioArbol = 99.00;
    else
        precioArbol = 199.00;

    cout << "Contratar entrega (s/n): ";
    cin >> entrega;

    double costeArboles = numArboles * precioArbol;
    double costeEntrega = 0;
    double costePlantacion = 0;

    if (entrega == 's' || entrega == 'S') {

        cout << "Contratar plantacion (s/n): ";
        cin >> plantacion;

        if (plantacion == 's' || plantacion == 'S') {
            costePlantacion = 0.5 * costeArboles;   
        } else {
            costeEntrega = numArboles * 20.0;
            if (costeEntrega > 100.0)
                costeEntrega = 100.0;   
        }
    }

    double total = costeArboles + costeEntrega + costePlantacion;
    cout << fixed << setprecision(2);
    cout << "\n--- FACTURA ---\n";
    cout << "Precio por arbol:   " << precioArbol << " €\n";
    cout << "Coste arboles:      " << costeArboles << " €\n";
    cout << "Entrega:            " << costeEntrega << " €\n";
    cout << "Plantacion:         " << costePlantacion << " €\n";
    cout << "TOTAL:              " << total << " €\n";

    return 0;
}