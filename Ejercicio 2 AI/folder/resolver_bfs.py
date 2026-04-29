# resolver_bfs.py
# This is the main script that solves the 8-puzzle using Breadth-First Search.

from collections import deque
from estado import *
from acciones import *
from espacio import *

def soluciona_8puzzle(problema):
    # Queue stores tuples of (current_state, path_of_operators)
    cola = deque([(problema.estado_inicial, [])])
    visitados = set()
    # Convert list to tuple for the 'visited' set because lists aren't hashable
    visitados.add(tuple(problema.estado_inicial))
    
    nodos_explorados = 0

    while cola:
        estado_actual, camino = cola.popleft()
        nodos_explorados += 1

        # Check if we reached the goal
        if problema.es_objetivo(estado_actual):
            return camino, nodos_explorados

        # Explore neighbors (successors)
        for operador, nuevo_estado in estados_sucesores(estado_actual):
            estado_tuple = tuple(nuevo_estado)
            if estado_tuple not in visitados:
                visitados.add(estado_tuple)
                # Add new state and the updated path to the queue
                cola.append((nuevo_estado, camino + [operador]))

    return None, nodos_explorados

if __name__ == "__main__":
    p = Problema()
    # Define a simple problem (only a few moves away)
    inicio = "123405678"
    objetivo = "123456780"
    p.representacion_problema(inicio, objetivo)

    print("--- STARTING BFS SEARCH ---")
    solucion, total_nodos = soluciona_8puzzle(p)

    if solucion:
        print(f"Solution found in {len(solucion)} moves!")
        print(f"Nodes explored: {total_nodos}")
        print(f"Path: {solucion}")
        
        # Visualize the steps
        temp_estado = p.estado_inicial
        print("\nInitial State:")
        imprimir_tablero(temp_estado)
        
        for paso in solucion:
            print(f"\nMove: {paso}")
            temp_estado = aplica_operador(temp_estado, paso)
            imprimir_tablero(temp_estado)
    else:
        print("No solution found.")