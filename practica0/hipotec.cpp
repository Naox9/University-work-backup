#include <iostream>
#include <iomanip>
#include <cmath>
using namespace std;

int main() {

    double L, Rate;
    int N;

    cout << "Credito: ";
    cin >> L;
    cout << "Interes mensual (%): ";
    cin >> Rate;
    cout << "Numero de pagos: ";
    cin >> N;

    Rate /= 100.0;

    double mensualidad = (Rate * pow(1 + Rate, N)) /
                         (pow(1 + Rate, N) - 1) * L;
    double pagoTotal = mensualidad * N;
    double interesTotal = pagoTotal - L;

    cout << fixed << setprecision(2) << endl;
    cout << "Interes total:    " << interesTotal << " €" << endl;
    cout << "Credito:          " << L << " €" << endl;
    cout << "Interes mensual:  " << Rate * 100 << "%" << endl;
    cout << "Numero de pagos:  " << N << endl;
    cout << "Mensualidad:      " << mensualidad << " €" << endl;
    cout << "Pago total:       " << pagoTotal << " €" << endl;
    

    return 0;
}