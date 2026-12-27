#Ariadna Sarai Lobato Brito-Sistemas distribuidos-7CM4

import random
import sys

n = int(sys.argv[1])
# Si se pasa un segundo argumento "-v" se imprimen las posiciones
verbose = len(sys.argv) > 2 and sys.argv[2] == "-v"

letras = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
partes = []

# Generar n palabras de 3 letras mayusculas separadas por un espacio
for _ in range(n):
    partes.append(random.choice(letras))
    partes.append(random.choice(letras))
    partes.append(random.choice(letras))
    partes.append(" ")

cadenota = "".join(partes)

# Buscar la subcadena "IPN" con find
ocurrencias = 0
pos = cadenota.find("IPN")
while pos != -1:
    ocurrencias += 1
    if verbose:
        print("IPN encontrado en la posicion", pos)
    pos = cadenota.find("IPN", pos + 1)

print(ocurrencias)
