package minheap;

public class Nodo implements Comparable<Nodo> {
    private int clave;
    private String descripcion;

    public Nodo(int clave) {
        this.clave = clave;
        this.descripcion = "";
    }

    public Nodo(int clave, String descripcion) {
        this.clave = clave;
        this.descripcion = descripcion != null ? descripcion : "";
    }

    public int getClave() {
        return clave;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public int compareTo(Nodo otro) {
        return Integer.compare(this.clave, otro.clave);
    }

    @Override
    public String toString() {
        if (descripcion == null || descripcion.isEmpty()) {
            return String.valueOf(clave);
        }
        return clave + " (" + descripcion + ")";
    }
}