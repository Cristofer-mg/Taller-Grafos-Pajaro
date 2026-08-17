public class Main {

    public static void main(String[] args) {

        System.out.println("EJERCICIO 1 - MATRIZ DE ADYACENCIA");

        GrafoMatriz gm = new GrafoMatriz(4);

        gm.agregarArista(1, 2);
        gm.agregarArista(2, 3);
        gm.agregarArista(3, 4);
        gm.agregarArista(4, 1);
        gm.agregarArista(1, 3);

        gm.mostrarMatriz();

        System.out.println("¿Existe arista entre 2 y 4? "
                + gm.existeArista(2, 4));

        System.out.println();

        System.out.println("EJERCICIO 2 - LISTA DE ADYACENCIA");

        GrafoLista gl = new GrafoLista();

        gl.agregarArista("X", "Y");
        gl.agregarArista("Y", "Z");
        gl.agregarArista("Z", "W");
        gl.agregarArista("W", "X");
        gl.agregarArista("Y", "W");

        gl.mostrarGrafo();

        System.out.println("Grado del vértice Y: "
                + gl.obtenerGrado("Y"));

        System.out.println();

        System.out.println("EJERCICIO 3 - GRAFO CONEXO");

        System.out.println("¿El grafo es conexo? "
                + gl.esConexo());
    }
}
