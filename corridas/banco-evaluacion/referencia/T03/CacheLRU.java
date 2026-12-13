package tareas;
import java.util.*;
public class CacheLRU<K, V> {
    private final int cap; private final LinkedHashMap<K, V> m;
    public CacheLRU(int c) { if (c <= 0) throw new IllegalArgumentException(); cap = c; m = new LinkedHashMap<>(16, 0.75f, true); }
    public V obtener(K k) { return m.get(k); }
    public void poner(K k, V v) { m.put(k, v); if (m.size() > cap) { K e = m.keySet().iterator().next(); m.remove(e); } }
    public boolean contiene(K k) { return m.containsKey(k); }
    public int tamanio() { return m.size(); }
}
