package minheap;

import java.util.ArrayList;
import java.util.List;

public class MinHeap {
    private ArrayList<Nodo> monticulo;

    public MinHeap() {
        this.monticulo = new ArrayList<>();
    }

    public MinHeap(List<Nodo> elementos) {
        this.monticulo = new ArrayList<>();
        heapify(elementos);
    }

    public List<Nodo> obtenerElementos() {
        return new ArrayList<>(monticulo);
    }

    public boolean estaVacio() {
        return monticulo.isEmpty();
    }

    public int tamano() {
        return monticulo.size();
    }

    private int indicePadre(int i) {
        return (i - 1) / 2;
    }

    private int indiceHijoIzquierdo(int i) {
        return 2 * i + 1;
    }

    private int indiceHijoDerecho(int i) {
        return 2 * i + 2;
    }

    private void intercambiar(int i, int j) {
        Nodo temporal = monticulo.get(i);
        monticulo.set(i, monticulo.get(j));
        monticulo.set(j, temporal);
    }

    public void insertar(int clave) {
        insertar(clave, "");
    }

    public void insertar(int clave, String descripcion) {
        Nodo nuevoNodo = new Nodo(clave, descripcion);
        monticulo.add(nuevoNodo);
        int indiceActual = monticulo.size() - 1;
        upHeapify(indiceActual);
    }

    public void upHeapify(int indice) {
        if (indice <= 0 || indice >= monticulo.size()) {
            return;
        }

        int padre = indicePadre(indice);
        if (padre < 0) {
            return;
        }

        if (monticulo.get(indice).getClave() < monticulo.get(padre).getClave()) {
            intercambiar(indice, padre);
            // Llamada recursiva en la nueva posición del nodo
            upHeapify(padre);
            // Verificación recursiva adicional por si la posición original aún requiere ajuste
            if (indice < monticulo.size()) {
                upHeapify(indice);
            }
        }
    }

    public Nodo eliminarMin() {
        if (monticulo.isEmpty()) {
            return null;
        }

        Nodo minimo = monticulo.get(0);
        int ultimoIndice = monticulo.size() - 1;
        Nodo ultimoElemento = monticulo.remove(ultimoIndice);

        if (!monticulo.isEmpty()) {
            monticulo.set(0, ultimoElemento);
            downHeapify(0);
        }

        return minimo;
    }

    public void downHeapify(int indice) {
        int n = monticulo.size();
        if (indice < 0 || indice >= n) {
            return;
        }

        int izq = indiceHijoIzquierdo(indice);
        int der = indiceHijoDerecho(indice);
        int menor = indice;

        if (izq < n && monticulo.get(izq).getClave() < monticulo.get(menor).getClave()) {
            menor = izq;
        }

        if (der < n && monticulo.get(der).getClave() < monticulo.get(menor).getClave()) {
            menor = der;
        }

        if (menor != indice) {
            intercambiar(indice, menor);
            // Bajar el nodo desplazado a su nueva posición
            downHeapify(menor);
            // Re-verificar el índice actual recursivamente para garantizar orden exhaustivo
            downHeapify(indice);
        }
    }

 
    public Nodo peek() {
        if (monticulo.isEmpty()) {
            return null;
        }
        return monticulo.get(0);
    }


    public void heapify(int[] arregloDesordenado) {
        ArrayList<Nodo> listaTemporal = new ArrayList<>();
        if (arregloDesordenado != null) {
            for (int valor : arregloDesordenado) {
                listaTemporal.add(new Nodo(valor));
            }
        }
        heapify(listaTemporal);
    }

    public void heapify(List<Nodo> nodosDesordenados) {
        this.monticulo = new ArrayList<>();
        if (nodosDesordenados == null || nodosDesordenados.isEmpty()) {
            return;
        }

        for (Nodo nodo : nodosDesordenados) {
            if (nodo != null) {
                this.monticulo.add(new Nodo(nodo.getClave(), nodo.getDescripcion()));
            }
        }

        construirHeapRecursivo((this.monticulo.size() / 2) - 1);
    }

    private void construirHeapRecursivo(int indice) {
        if (indice < 0) {
            return;
        }
        downHeapify(indice);
        construirHeapRecursivo(indice - 1);
    }

    public void imprimirMonticulo() {
        if (monticulo.isEmpty()) {
            System.out.println("El montículo está vacío.");
            return;
        }
        System.out.println("Arreglo interno (índice 0 = cima): " + monticulo);
        for (int i = 0; i < monticulo.size(); i++) {
            int izq = indiceHijoIzquierdo(i);
            int der = indiceHijoDerecho(i);
            String sIzq = izq < monticulo.size() ? monticulo.get(izq).toString() : "null";
            String sDer = der < monticulo.size() ? monticulo.get(der).toString() : "null";
            System.out.printf("  [%d] %s -> Izq: %s | Der: %s%n",
                    i, monticulo.get(i).toString(), sIzq, sDer);
        }
    }
}