/**
 * @file contacto.cpp
 * @brief Implementacion del TDA Contacto
 */

#include "contacto.h"
#include <iostream>

/*
__

 FUNCION DE ABSTRACCION
   Un objeto de la clase Contacto representa a una persona con identificacion
   unica (nombre) y listas de formas de comunicacion (telefonos, correos)
   y clasificacion (etiquetas).

 INVARIANTE DE REPRESENTACION
   - El objeto set<string> etiquetas garantiza automaticamente que no
     existan etiquetas duplicadas y que esten ordenadas alfabeticamente.
   - Los vectores telefonos y correos pueden crecer dinamicamente.
__
*/

using namespace std;

Contacto::Contacto() {
    nombre = "";
}

Contacto::Contacto(string nom) {
    nombre = nom;
}

void Contacto::setNombre(string nom) {
    nombre = nom;
}

string Contacto::getNombre() const {
    return nombre;
}

void Contacto::addTelefono(string telefono) {
    telefonos.push_back(telefono);
}

void Contacto::addCorreo(string correo) {
    correos.push_back(correo);
}

void Contacto::addEtiqueta(string etiqueta) {
    // El contenedor set maneja automaticamente los duplicados
    etiquetas.insert(etiqueta);
}

bool Contacto::tieneEtiqueta(string etiqueta) const {
    return etiquetas.find(etiqueta) != etiquetas.end();
}

set<string> Contacto::getEtiquetas() const {
    return etiquetas;
}

vector<string> Contacto::getTelefonos() const {
    return telefonos;
}

vector<string> Contacto::getCorreos() const {
    return correos;
}

bool Contacto::operator==(const Contacto &c) const {
    return nombre == c.nombre;
}

ostream& operator<<(ostream &os, const Contacto &c) {
    os << "Nombre: " << c.nombre << endl;

    os << "Telefonos: ";
    for (size_t i = 0; i < c.telefonos.size(); ++i) {
        os << c.telefonos[i] << " ";
    }
    os << endl;

    os << "Correos: ";
    for (size_t i = 0; i < c.correos.size(); ++i) {
        os << c.correos[i] << " ";
    }
    os << endl;

    os << "Etiquetas: ";
    for (set<string>::iterator it = c.etiquetas.begin(); it != c.etiquetas.end(); ++it) {
        os << *it << " ";
    }
    os << endl;

    return os;
}