#!/bin/bash


# Tamaños de prueba (puedes ajustarlos)
for tam in $(seq 1000 1000 9000); 
do
    # Búsqueda secuencial (algoritmo 0)
    ./busquedas $tam 0 >> "tiempos_seq.dat"

    # Búsqueda binaria (algoritmo 1)
    ./busquedas $tam 1 >> "tiempos_bin.dat"
done

echo "Ejecuciones completadas."
echo "Resultados guardados en $archivo_secuencial y $archivo_binaria"
