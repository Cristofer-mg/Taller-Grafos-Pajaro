import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GrafoLista {

    private final Map<String, List<String>> listaAdyacencia;

    public GrafoLista() {
        listaAdyacencia = new HashMap<>();
    }

    public void agregarVertice(String vertice) {
        if (!listaAdyacencia.containsKey(vertice)) {
            listaAdyacencia.put(vertice, new ArrayList<>());
        }
    }

    public void agregarArista(String v1, String v2) {
        agregarVertice(v1);
        agregarVertice(v2);

        listaAdyacencia.get(v1).add(v2);
        listaAdyacencia.get(v2).add(v1);
    }

    public void mostrarGrafo() {
        System.out.println("Lista de adyacencia:");

        for (String vertice : listaAdyacencia.keySet()) {
            System.out.print(vertice + " -> ");

            List<String> vecinos = listaAdyacencia.get(vertice);

            for (int i = 0; i < vecinos.size(); i++) {
                System.out.print(vecinos.get(i));

                if (i < vecinos.size() - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println();
        }
    }

    public int obtenerGrado(String vertice) {
        if (!listaAdyacencia.containsKey(vertice)) {
            return -1;
        }

        return listaAdyacencia.get(vertice).size();
    }

    public boolean esConexo() {
        if (listaAdyacencia.isEmpty()) {
            return true;
        }

        String inicio = listaAdyacencia.keySet().iterator().next();

        List<String> visitados = new ArrayList<>();

        dfs(inicio, visitados);

        return visitados.size() == listaAdyacencia.size();
    }

    private void dfs(String vertice, List<String> visitados) {
        visitados.add(vertice);

        for (String vecino : listaAdyacencia.get(vertice)) {
            if (!visitados.contains(vecino)) {
                dfs(vecino, visitados);
            }
        }
    }
}
