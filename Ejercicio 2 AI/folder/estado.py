
def representacion_estado(cadena_digitos):
    """
    Converts a string of 9 unique digits into a list of 9 integers.
    Example: "123456780" -> [1, 2, 3, 4, 5, 6, 7, 8, 0]
    """
    # Convert each character in the string to an integer and store in a list [cite: 122]
    return [int(d) for d in cadena_digitos]

def imprimir_tablero(estado):
    """
    Prints a visual 3x3 representation of the board.
    The value 0 is displayed as a blank space for better readability.
    """
    for i in range(0, 9, 3):
        # Slice the list to get rows of 3 [cite: 124]
        fila = estado[i:i+3]
        # Replace 0 with a blank space and join with pipes for a clear UI
        print(" | ".join(str(val) if val != 0 else " " for val in fila))
        if i < 6:
            print("-" * 9)

class Problema:
    """
    Represents the 8-puzzle problem containing the initial and goal states.
    """
    def __init__(self):
        self.estado_inicial = None
        self.estado_objetivo = None

    def representacion_problema(self, cadena_inicial, cadena_objetivo):
        """
        Sets the initial and objective states from input strings[cite: 127].
        """
        self.estado_inicial = representacion_estado(cadena_inicial)
        self.estado_objetivo = representacion_estado(cadena_objetivo)

    def es_objetivo(self, estado_actual):
        """
        Returns True if the given state matches the goal state, False otherwise[cite: 130].
        """
        return estado_actual == self.estado_objetivo

# Verification block (Optional, can be removed before submission)
if __name__ == "__main__":
    p = Problema()
    # Example input: Goal state is 1 2 3 / 4 5 6 / 7 8 _
    p.representacion_problema("123456780", "123456780")
    
    print("Initial State Visualized:")
    imprimir_tablero(p.estado_inicial)
    
    print("\nIs the initial state the goal?", p.es_objetivo(p.estado_inicial))