#include <iostream>
#include <iomanip>
using namespace std;
int main() {
    cout << fixed << setprecision(2) << setw(9) << 34.743 << endl;
    cout << fixed << setprecision(3) << setw(5) << 6.0 << endl;
    cout << fixed << 5.328e+12 << endl;
    cout << left << setw(7) << 65 << endl;
    return 0;
}