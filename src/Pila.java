public class Pila {
    private Nodo tope;

    public Pila() {
        this.tope = null;
    }

    public boolean estaVacia() {
        return tope == null;
    }

    public void push(String nombre, String tipo) {
        Nodo nuevo = new Nodo(nombre, tipo);
        nuevo.setSiguiente(tope);
        tope = nuevo;
    }

    public String pop() {
        if (estaVacia()) {
            return "La pila está vacía";
        }
        String info = tope.toString();
        tope = tope.getSiguiente();
        return info;
    }

    public String peek() {
        if (estaVacia()) {
            return "La pila está vacía";
        }
        return tope.toString();
    }

    public void mostrar() {
        Nodo actual = tope;
        while (actual != null) {
            System.out.println(actual);
            actual = actual.getSiguiente();
        }
    }
}
