/**
 * @file contacto.h
 * @brief Especificación del TDA Contacto
 */

#ifndef CONTACTO_H
#define CONTACTO_H

#include <string>
#include <vector>
#include <set>
#include <iostream>

using namespace std;

/**
 * @brief T.D.A. Contacto
 * Representa una persona con nombre, telefonos, correos y etiquetas.
 * * @invariant
 * - El nombre no puede ser una cadena vacia.
 * - Las etiquetas se almacenan ordenadas y sin repeticiones.
 */
class Contacto {
private:
    string nombre;
    vector<string> telefonos;
    vector<string> correos;
    set<string> etiquetas;

public:
    /**
     * @brief Constructor por defecto. Crea un contacto vacio.
     */
    Contacto();

    /**
     * @brief Constructor con parametros.
     * @param nom Nombre del contacto.
     * @pre nom no debe estar vacío.
     */
    Contacto(string nom);

    /**
     * @brief Modifica el nombre del contacto.
     * @param nom Nuevo nombre.
     */
    void setNombre(string nom);

    /**
     * @brief Devuelve el nombre del contacto.
     * @return string con el nombre.
     */
    string getNombre() const;

    /**
     * @brief Añade un telefono al contacto.
     * @param telefono Numero de teléfono.
     */
    void addTelefono(string telefono);

    /**
     * @brief Añade un correo electronico.
     * @param correo Dirección de email.
     */
    void addCorreo(string correo);

    /**
     * @brief Añade una etiqueta.
     * @param etiqueta Etiqueta a añadir.
     * @post Si ya existe, no se duplica.
     */
    void addEtiqueta(string etiqueta);

    /**
     * @brief Comprueba si existe una etiqueta.
     * @param etiqueta Etiqueta a buscar.
     * @return true si el contacto tiene esa etiqueta.
     */
    bool tieneEtiqueta(string etiqueta) const;

    /**
     * @brief Devuelve las etiquetas.
     * @return set de etiquetas.
     */
    set<string> getEtiquetas() const;

    /**
     * @brief Devuelve los teléfonos.
     * @return vector de teléfonos.
     */
    vector<string> getTelefonos() const;

    /**
     * @brief Devuelve los correos.
     * @return vector de correos.
     */
    vector<string> getCorreos() const;

    /**
     * @brief Comparacion por igualdad de nombres.
     * @param c Contacto a comparar.
     * @return true si tienen el mismo nombre.
     */
    bool operator==(const Contacto &c) const;

    /**
     * @brief Salida por flujo.
     */
    friend ostream& operator<<(ostream &os, const Contacto &c);
};

#endif