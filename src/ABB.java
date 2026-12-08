public class ABB {
    public Nodo R;

    public ABB() {
        this.R = null;
    }

    public int comparar(char a, char b) {
        char la = Character.toLowerCase(a);
        char lb = Character.toLowerCase(b);
        if (la != lb) {
            return Character.compare(la, lb);
        }
        return Character.compare(a, b);
    }

    public Nodo insertar(Nodo n, char v) {
        if (n == null) {
            return new Nodo(v);
        }
        if (comparar(v, n.info) < 0) {
            n.izq = insertar(n.izq, v);
        } else {
            n.der = insertar(n.der, v);
        }
        return n;
    }

    public void preOrder(Nodo n) {
        if (n != null) {
            System.out.print(n.info + " ");
            preOrder(n.izq);
            preOrder(n.der);
        }
    }

    public void inOrder(Nodo n) {
        if (n != null) {
            inOrder(n.izq);
            System.out.print(n.info + " ");
            inOrder(n.der);
        }
    }

    public void postOrder(Nodo n) {
        if (n != null) {
            postOrder(n.izq);
            postOrder(n.der);
            System.out.print(n.info + " ");
        }
    }

    public void liberar(Nodo n) {
        if (n != null) {
            liberar(n.izq);
            liberar(n.der);
            n.izq = null;
            n.der = null;
        }
    }

    public void inicializar() {
        liberar(R);
        R = null;
    }

    public Nodo buscar(Nodo n, char v) {
        if (n == null) {
            return null;
        }
        int cmp = comparar(v, n.info);
        if (cmp == 0) {
            return n;
        } else if (cmp < 0) {
            return buscar(n.izq, v);
        } else {
            return buscar(n.der, v);
        }
    }

    public int buscarNivel(Nodo n, char v, int nivel) {
        if (n == null) {
            return -1;
        }
        int cmp = comparar(v, n.info);
        if (cmp == 0) {
            return nivel;
        } else if (cmp < 0) {
            return buscarNivel(n.izq, v, nivel + 1);
        } else {
            return buscarNivel(n.der, v, nivel + 1);
        }
    }

    public Nodo buscarPadre(Nodo actual, Nodo objetivo) {
        if (actual == null || actual == objetivo) {
            return null;
        }
        if (actual.izq == objetivo || actual.der == objetivo) {
            return actual;
        }
        if (comparar(objetivo.info, actual.info) < 0) {
            return buscarPadre(actual.izq, objetivo);
        } else {
            return buscarPadre(actual.der, objetivo);
        }
    }

    public Nodo eliminar(Nodo n, char v) {
        Nodo E = buscar(n, v);
        if (E == null) {
            return null;
        }

        if (E.izq != null && E.der != null) {
            Nodo padreT = E;
            Nodo T = E.izq;
            while (T.der != null) {
                padreT = T;
                T = T.der;
            }
            char temp = E.info;
            E.info = T.info;
            T.info = temp;

            if (padreT.izq == T) {
                padreT.izq = T.izq;
            } else {
                padreT.der = T.izq;
            }
            T.izq = null;
            return T;
        }
        if (E == R) {
            if (E.izq != null) {
                R = E.izq;
                E.izq = null;
            } else if (E.der != null) {
                R = E.der;
                E.der = null;
            } else {
                R = null;
            }
            return E;
        }

        Nodo P = buscarPadre(R, E);
        if (E.izq != null) {
            if (P.izq == E) {
                P.izq = E.izq;
            } else {
                P.der = E.izq;
            }
            E.izq = null;
            return E;
        }
        if (E.der != null) {
            if (P.izq == E) {
                P.izq = E.der;
            } else {
                P.der = E.der;
            }
            E.der = null;
            return E;
        }
        if (P.izq == E) {
            P.izq = null;
        } else {
            P.der = null;
        }
        return E;
    }
}
