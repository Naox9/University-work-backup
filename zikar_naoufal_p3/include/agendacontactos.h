/**
 * @file agendacontactos.h
 * @brief Especificacion del TDA AgendaContactos
 */

#ifndef AGENDACONTACTOS_H
#define AGENDACONTACTOS_H

#include "contacto.h"
#include <map>
#include <string>
#include <vector>
#include <iostream>

using namespace std;

/**
 * @brief T.D.A. AgendaContactos
 * Gestiona una coleccion de contactos permitiendo la insercion,
 * borrado y busqueda mediante el nombre.
 * * @invariant
 * - No puede haber dos contactos con el mismo nombre (garantizado por std::map).
 */
class AgendaContactos {
private:
    /**
     * @brief Contenedor principal.
     * Clave: Nombre del contacto (string).
     * Valor: Objeto Contacto.
     */
    map<string, Contacto> datos;

public:
    /**
     * @brief Constructor por defecto. Crea una agenda vacia.
     */
    AgendaContactos();

    /**
     * @brief Añade un contacto a la agenda.
     * @param c El contacto a añadir.
     * @post Si ya existia un contacto con el mismo nombre, se actualiza.
     */
    void aniadirContacto(const Contacto &c);

    /**
     * @brief Elimina un contacto dado su nombre.
     * @param nombre Nombre del contacto a borrar.
     * @return true si se elimino, false si no existia.
     */
    bool eliminarContacto(string nombre);

    /**
     * @brief Busca un contacto por su nombre.
     * @param nombre Nombre a buscar.
     * @param c Referencia donde se guardara el contacto si se encuentra.
     * @return true si se encontro, false en caso contrario.
     */
    bool getContacto(string nombre, Contacto &c) const;

    /**
     * @brief Devuelve todos los contactos que tengan una etiqueta especifica.
     * @param etiqueta La etiqueta a filtrar (ej: "Trabajo").
     * @return vector<Contacto> lista de contactos que cumplen el criterio.
     */
    vector<Contacto> buscarPorEtiqueta(string etiqueta) const;

    /**
     * @brief Carga contactos desde un fichero de texto.
     * @param nombreFichero Ruta al fichero (ej: "datos/agenda.txt").
     * @return true si se cargo correctamente, false si hubo error.
     */
    bool cargarDatos(string nombreFichero);

    /**
     * @brief Muestra todos los contactos de la agenda.
     */
    friend ostream& operator<<(ostream &os, const AgendaContactos &agenda);
};

#endif