# espacio.py
# This file defines the successor function to explore the state space.

from estado import *
from acciones import *

def estados_sucesores(estado):
    """
    Given a state, returns a list of all possible successor states.
    Each element in the list is a tuple: (name_of_operator, resulting_state)
    """
    sucesores = []
    operadores = ['Up', 'Down', 'Left', 'Right']
    
    for op in operadores:
        # Check if the move is applicable
        # We use the generic check logic or call specific ones
        aplicable = False
        if op == 'Up': aplicable = es_aplicable_Up(estado)
        elif op == 'Down': aplicable = es_aplicable_Down(estado)
        elif op == 'Left': aplicable = es_aplicable_Left(estado)
        elif op == 'Right': aplicable = es_aplicable_Right(estado)
        
        if aplicable:
            nuevo_estado = aplica_operador(estado, op)
            sucesores.append((op, nuevo_estado))
            
    return sucesores

# Verification block
if __name__ == "__main__":
    # Test state with 0 in the middle (should have 4 successors)
    test_state = [1, 2, 3, 4, 0, 5, 6, 7, 8]
    print("Current State:")
    imprimir_tablero(test_state)
    
    sucs = estados_sucesores(test_state)
    print(f"\nFound {len(sucs)} successors:")
    for op, st in sucs:
        print(f"Move: {op}")
        imprimir_tablero(st)
        print("-" * 5)