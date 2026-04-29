#include<iostream>

using namespace std;


// Prototypes
void insertionSort(int [], int );
void insertionSortPtr(int * [], int );


// Classes
class Buque {
    private:
        string nombre;
        int numPlazas;
    public:
        int *vehiculos;
        int **arrPtr;
        int nVeh;
        Buque(string n);
        ~Buque();
        void compruebaPlazas(int);
        void addVehiculos(int, int []);
        void show(); // Muestra la lista original de vehículos a embarcar
        void showSorted(); // Muestra la lista ordenada de vehículos a embarcar
};

void prepararEmbarque(Buque *);


Buque::Buque(string n) {
    nombre = n;
    if (nombre == "Ceitil") {
        numPlazas = 20;
    } else if (nombre == "Volaó") {
        numPlazas = 10;
    }
}

/***************************************
 * Ejercicio: elimina las variables 
 * creadas en tiempo de ejecución para
 * liberar memoria.
 ***************************************/
Buque::~Buque(){
    //pora liberar la memoria
    delete[] vehiculos;
    delete[] arrPtr;
}


void Buque::compruebaPlazas(int n) {
    if (n > numPlazas) {
        cout << "El buque " << nombre << " dispone ";
        cout << "de " << numPlazas << " plazas\n";
        exit(1);
    } else if (n < 1) {
        cout << "No hay vehículos para embarcar.\n";
        exit(1);
    }
}


/*******************************************************
 * Ejercicio: Inicializa vehiculos y arrPtr
 * de forma adecuada a los valores de los vehículos y
 * sus direcciones.
 *******************************************************/
void Buque::addVehiculos(int nV, int veh[]) {
    nVeh = nV;
    //guardar memoria dinamica para los datos y punteros
    vehiculos = new int[nVeh];
    arrPtr = new int*[nVeh];
    for (int i = 0; i < nVeh; i++) {
        *(vehiculos + i) = *(veh + i); 
        *(arrPtr + i) = (vehiculos + i);
    }
}

/*************************************
 * Ejercicio: Implementa la función 
 * para mostrar la lista original
 * mediante aritmética de punteros.
 *************************************/
void Buque::show(){
    cout << "Los vehículos en el orden original son:\n";
    for (int i = 0; i < nVeh; i++) {
        cout << *(vehiculos + i) << " ";
    }
    cout << endl;
}

/*************************************
 * Ejercicio: Muestra la lista de vehículos 
 * ordenada mediante el array de punteros
 * arrPtr.
 *************************************/
void Buque::showSorted(){
    cout << "Los vehículos en orden de embarque son:\n";
    for (int i = 0; i < nVeh; i++) {
        // para obtener el valor que apunte al puntero
        cout << **(arrPtr + i) << " ";
    }
   cout << endl;
}


// Main function
int main() {

    string nombreBuque;
    int numBuq = -1;
    int numVeh;
    int *ptr;

    while (numBuq != 0 && numBuq != 1) {
        cout << "¿Qué buque quiere gestionar?\n";
        cout << "0 - Ceitil, 1 - Volaó\n";
        cin >> numBuq;
    }

    if (numBuq == 0)
        nombreBuque = "Ceitil";
    else
        nombreBuque = "Volaó";

    Buque buque = Buque(nombreBuque);

    cout << "¿Cuántos vehículos van a embarcar? ";
    cin >> numVeh;
    buque.compruebaPlazas(numVeh);

    cout << "Introduce la lista de vehículos que va a embarcar";
    cout << " (0 - coche pequeño, 1 - coche grande";
    cout << ", 2 - furgón, 3 - camión)\n";
    ptr = new int[numVeh];
    for (int i=0; i<numVeh; i++) {
        cout << "Vehículo " << i+1 << ": ";
        cin >> *(ptr+i);
    }

    buque.addVehiculos(numVeh, ptr);
    buque.show();

    /********************
     * Ejercicio: cread un puntero a Buque
     * para almacenar la dirección del objeto
     * buque.
     */
    Buque *ptrBuque = &buque; 
 
    // Pasad el puntero a Buque como argumento
    prepararEmbarque(ptrBuque);

    delete [] ptr;
}



/*******************************************
 ***************** Functions ***************
 *******************************************/


/******************************************************
 * Ejercicio: Modificad el algoritmo insertionSort 
 * para ordenar el arrPtr según los valores de vehiculos.
 * Es decir, modificad los punteros para que apunten 
 * a los elementos de vehiculos en orden.
 *****************************************************/
void insertionSort(int arr[], int n)
{
    int i, key, j;
    for (i = 1; i < n; i++) {
        key = arr[i];
        j = i - 1;

        // Move elements of arr[0..i-1],
        // that are greater than key, to one
        // position ahead of their
        // current position
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j = j - 1;
        }
        arr[j + 1] = key;
    }
}


void insertionSortPtr(int *arr[], int n)
{
    int i, j;
    int *key; 
    for (i = 1; i < n; i++) {
        key = *(arr + i);
        j = i - 1;
        // Comparamos los valores apuntados y movemos los punteros
        while (j >= 0 && **(arr + j) > *key) {
            *(arr + j + 1) = *(arr + j);
            j = j - 1;
        }
        *(arr + j + 1) = key;
    }
}

/*********************************************
 * Ejercicio: ordena los vehículos para el 
 * embarque y muestra el orden final.
 *********************************************/
void prepararEmbarque(Buque *objPtr) {
    insertionSortPtr(objPtr->arrPtr, objPtr->nVeh);
    // para mostrar la lista ordenada
    objPtr->showSorted();
}


