public class Nodo {
    public char info;
    public Nodo izq;
    public Nodo der;

    public Nodo(char v) {
        this.info = v;
        this.izq = null;
        this.der = null;
    }
}
