# acciones.py
# This file defines the operators, their preconditions, and the transition function.

from estado import *

# --- Preconditions ---
# These functions check if the blank space (0) can move in a certain direction.

def es_aplicable_Up(estado):
    """True if 0 is not in the top row (indices 0, 1, 2)."""
    indice_vacio = estado.index(0)
    return indice_vacio not in [0, 1, 2]

def es_aplicable_Down(estado):
    """True if 0 is not in the bottom row (indices 6, 7, 8)."""
    indice_vacio = estado.index(0)
    return indice_vacio not in [6, 7, 8]

def es_aplicable_Left(estado):
    """True if 0 is not in the left column (indices 0, 3, 6)."""
    indice_vacio = estado.index(0)
    return indice_vacio not in [0, 3, 6]

def es_aplicable_Right(estado):
    """True if 0 is not in the right column (indices 2, 5, 8)."""
    indice_vacio = estado.index(0)
    return indice_vacio not in [2, 5, 8]

# --- Transition Functions (Modular) ---
# Each function creates a NEW state by swapping 0 with the target tile.

def mover_Up(estado):
    nuevo_estado = estado[:] # Create a copy to avoid modifying original
    idx = nuevo_estado.index(0)
    nuevo_estado[idx], nuevo_estado[idx - 3] = nuevo_estado[idx - 3], nuevo_estado[idx]
    return nuevo_estado

def mover_Down(estado):
    nuevo_estado = estado[:]
    idx = nuevo_estado.index(0)
    nuevo_estado[idx], nuevo_estado[idx + 3] = nuevo_estado[idx + 3], nuevo_estado[idx]
    return nuevo_estado

def mover_Left(estado):
    nuevo_estado = estado[:]
    idx = nuevo_estado.index(0)
    nuevo_estado[idx], nuevo_estado[idx - 1] = nuevo_estado[idx - 1], nuevo_estado[idx]
    return nuevo_estado

def mover_Right(estado):
    nuevo_estado = estado[:]
    idx = nuevo_estado.index(0)
    nuevo_estado[idx], nuevo_estado[idx + 1] = nuevo_estado[idx + 1], nuevo_estado[idx]
    return nuevo_estado

# --- General Transition Function ---

def aplica_operador(estado, operador):
    """
    Applies the specified operator to the state and returns the new state.
    """
    if operador == 'Up' and es_aplicable_Up(estado):
        return mover_Up(estado)
    elif operador == 'Down' and es_aplicable_Down(estado):
        return mover_Down(estado)
    elif operador == 'Left' and es_aplicable_Left(estado):
        return mover_Left(estado)
    elif operador == 'Right' and es_aplicable_Right(estado):
        return mover_Right(estado)
    return estado # Return same state if not applicable

# Verification block
if __name__ == "__main__":
    # Test: Move 0 Up from the middle
    test_state = [1, 2, 3, 4, 0, 5, 6, 7, 8]
    print("Original State:")
    imprimir_tablero(test_state)
    
    if es_aplicable_Up(test_state):
        print("\nApplying 'Up':")
        nuevo = aplica_operador(test_state, 'Up')
        imprimir_tablero(nuevo)