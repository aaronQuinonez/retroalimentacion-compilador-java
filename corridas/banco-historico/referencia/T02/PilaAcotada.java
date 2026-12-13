package tareas;
import java.util.*;
public class PilaAcotada<T> {
    private final int cap; private final Deque<T> d = new ArrayDeque<>();
    public PilaAcotada(int c) { if (c <= 0) throw new IllegalArgumentException(); cap = c; }
    public void apilar(T e) { if (d.size() >= cap) throw new IllegalStateException(); d.push(e); }
    public T desapilar() { if (d.isEmpty()) throw new NoSuchElementException(); return d.pop(); }
    public T cima() { if (d.isEmpty()) throw new NoSuchElementException(); return d.peek(); }
    public int tamanio() { return d.size(); }
    public boolean estaVacia() { return d.isEmpty(); }
    public boolean estaLlena() { return d.size() == cap; }
}
