/**
 * @file main.cpp
 * @brief Programa principal de prueba para la Agenda de Contactos
 */

#include "agendacontactos.h"
#include <iostream>
#include <string>

using namespace std;

int main() {
    cout << "=== INICIO DE LAS PRUEBAS ===" << endl;

    //Crear la agenda
    AgendaContactos agenda;

    //Cargar contactos 
    cout << "\n[1] Cargando datos desde 'datos/agenda_contactos.txt'..." << endl;

    if (!agenda.cargarDatos("datos/agenda_contactos.txt")) {
        cerr << "ERROR: No se pudo abrir el fichero de datos." << endl;
        cerr << "Asegurate de que existe la carpeta 'datos' y el fichero 'agenda_contactos.txt'." << endl;
        return 1;
    }
    cout << "==>Carga completada." << endl;

    // Mostrar estado actual
    cout << agenda << endl;

    //busqueda
    cout << "[2] Probando busqueda (Mohamed Damoun)..." << endl;
    Contacto buscado;
    if (agenda.getContacto("Mohamed Damoun", buscado)) {
        cout << "==>Contacto encontrado:\n" << buscado << endl;
    } else {
        cout << "==>Error: No se encontro a Mohamed Damoun." << endl;
    }

    cout << "[3] Buscando etiqueta 'Amigos' (deben salir Naoufal y Naila)..." << endl;
    vector<Contacto> amigos = agenda.buscarPorEtiqueta("Amigos");
    cout << "--> Encontrados " << amigos.size() << " contactos con etiqueta 'Amigos':" << endl;
    for (size_t i = 0; i < amigos.size(); ++i) {
        cout << "   - " << amigos[i].getNombre() << endl;
    }

    //eliminacion
    cout << "\n[4] Eliminando a 'Naoufal Zikar'..." << endl;
    if (agenda.eliminarContacto("Naoufal Zikar")) {
        cout << "==>Contacto eliminado correctamente." << endl;
    } else {
        cout << "==>Error al eliminar." << endl;
    }

    cout << "\n=== ESTADO FINAL DE LA AGENDA ===" << endl;
    cout << agenda << endl;

    return 0;
}