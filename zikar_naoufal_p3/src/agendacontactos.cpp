/**
 * @file agendacontactos.cpp
 * @brief Implementacion del TDA AgendaContactos
 */

#include "agendacontactos.h"
#include <fstream>
#include <iostream>

/*
___

 FUNCION DE ABSTRACCION
   La clase AgendaContactos representa una libreta de direcciones donde
   los contactos se ordenan alfabeticamente por su nombre.

 INVARIANTE DE REPRESENTACION
   - El contenedor map<string, Contacto> asegura que los nombres (claves)
     sean unicos y esten ordenados.
___
*/

using namespace std;

AgendaContactos::AgendaContactos() {
    // El map se inicializa vacio automaticamente
}

void AgendaContactos::aniadirContacto(const Contacto &c) {
    // Usamos el nombre del contacto como clave
    // map::operator[] inserta si no existe, o actualiza si existe
    datos[c.getNombre()] = c;
}

bool AgendaContactos::eliminarContacto(string nombre) {
    // map::erase devuelve el numero de elementos borrados (0 o 1)
    return datos.erase(nombre) > 0;
}

bool AgendaContactos::getContacto(string nombre, Contacto &c) const {
    map<string, Contacto>::const_iterator it = datos.find(nombre);
    
    if (it != datos.end()) {
        c = it->second; // El value del map es el Contacto
        return true;
    }
    return false;
}

vector<Contacto> AgendaContactos::buscarPorEtiqueta(string etiqueta) const {
    vector<Contacto> resultados;
    
    // Recorremos todo el map
    for (map<string, Contacto>::const_iterator it = datos.begin(); it != datos.end(); ++it) {
        // it->second es el Contacto. Verificamos si tiene la etiqueta.
        if (it->second.tieneEtiqueta(etiqueta)) {
            resultados.push_back(it->second);
        }
    }
    return resultados;
}

bool AgendaContactos::cargarDatos(string nombreFichero) {
    ifstream entrada(nombreFichero);
    if (!entrada) {
        return false;
    }

    string linea;
    while (getline(entrada, linea)) {
        // 1. Limpiar \r (problematico en Windows/Linux mix)
        if (!linea.empty() && linea.back() == '\r') linea.pop_back();

        if (linea.empty()) continue; 
        
        Contacto c(linea);

        string dato;
        while (getline(entrada, dato)) {
            // 1. Limpiar \r tambien aqui
            if (!dato.empty() && dato.back() == '\r') dato.pop_back();

            if (dato == "end") break; // Fin del contacto actual
            if (dato.empty()) continue;

            if (dato.find('@') != string::npos) {
                c.addCorreo(dato);
            } else if (dato.find_first_not_of("0123456789") == string::npos) {
                c.addTelefono(dato);
            } else {
                c.addEtiqueta(dato);
            }
        }
        aniadirContacto(c);
    }
    entrada.close();
    return true;
}

ostream& operator<<(ostream &os, const AgendaContactos &agenda) {
    os << "--- AGENDA DE CONTACTOS (" << agenda.datos.size() << " entradas) ---" << endl;
    for (map<string, Contacto>::const_iterator it = agenda.datos.begin(); it != agenda.datos.end(); ++it) {
        os << it->second << endl; // Usa el operator<< de Contacto
        os << "-------------------------" << endl;
    }
    return os;
}