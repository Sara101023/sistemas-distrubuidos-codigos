import matplotlib.pyplot as plt
from matplotlib.patches import Polygon

# Vertices taken from the Java program output (Main.java)
triangulo_inicial = [(0, 2.309), (-2, -1.155), (2, -1.155)]
rectangulo_inicial = [(7, -1.5), (13, -1.5), (13, 1.5), (7, 1.5)]

triangulo_final = [(5, 5.309), (3, 1.845), (7, 1.845)]
rectangulo_final = [(5, 2.5), (11, 2.5), (11, 5.5), (5, 5.5)]


def dibujar_frame(ax, titulo, triangulo, rectangulo):
    tri = Polygon(triangulo, closed=True, edgecolor="blue", facecolor="lightblue", alpha=0.6)
    rect = Polygon(rectangulo, closed=True, edgecolor="red", facecolor="lightcoral", alpha=0.6)
    ax.add_patch(tri)
    ax.add_patch(rect)

    # Mark and label each vertex
    for x, y in triangulo:
        ax.plot(x, y, "bo")
        ax.annotate(f"({x:.1f}, {y:.1f})", (x, y), textcoords="offset points", xytext=(5, 5), fontsize=8)
    for x, y in rectangulo:
        ax.plot(x, y, "ro")
        ax.annotate(f"({x:.1f}, {y:.1f})", (x, y), textcoords="offset points", xytext=(5, 5), fontsize=8)

    ax.axhline(0, color="black", linewidth=0.8)
    ax.axvline(0, color="black", linewidth=0.8)
    ax.set_title(titulo)
    ax.set_xlabel("x")
    ax.set_ylabel("y")
    ax.grid(True, linestyle="--", alpha=0.5)
    ax.set_aspect("equal")
    ax.set_xlim(-5, 16)
    ax.set_ylim(-4, 9)


fig, (ax1, ax2) = plt.subplots(1, 2, figsize=(14, 6))

dibujar_frame(ax1, "Posicion inicial", triangulo_inicial, rectangulo_inicial)
dibujar_frame(ax2, "Posicion desplazada (dx=+5/-2, dy=+3/+4)", triangulo_final, rectangulo_final)

fig.suptitle("TrianguloEq y Rectangulo: posicion inicial vs desplazada", fontsize=13)
fig.tight_layout()
fig.savefig("figuras_frames.png", dpi=150)
plt.show()