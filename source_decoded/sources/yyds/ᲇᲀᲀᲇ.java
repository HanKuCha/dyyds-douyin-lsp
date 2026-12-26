package yyds;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public class ᲇᲀᲀᲇ implements Map, ᛸᛱᛳᛸ {
    public static final ᲇᲀᲀᲇ ᲁᲈᲁᛶ = new ᲇᲀᲀᲇ(ᛳᲀᛳᲀ.ᲇᛸᛵᛶ, 0);
    public final int ᛲᛲᛸᲈ;
    public final ᛳᲀᛳᲀ ᛴᛱᛲᛵ;

    public ᲇᲀᲀᲇ(ᛳᲀᛳᲀ r1, int i) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Set setEntrySet = entrySet();
        if (setEntrySet.isEmpty()) {
            return false;
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(((Map.Entry) it.next()).getValue(), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return new ᲈᲀᲁᛴ(this, (byte) 0);
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this.ᛲᛲᛸᲈ != map.size()) {
            return false;
        }
        Set<Map.Entry> setEntrySet = map.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : setEntrySet) {
            if (entry != null) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Object obj2 = get(key);
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(value, obj2) || (obj2 == null && !containsKey(key))) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return entrySet().hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.ᛲᛲᛸᲈ == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        return new ᲈᲀᲁᛴ(this, (byte) 1);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.ᛲᛲᛸᲈ;
    }

    public final String toString() {
        return ᲈᛴᛱᛵ.ᛲᛲᛱᲀ(entrySet(), ", ", "{", "}", new ᛸᛲᲁᲀ((Object) this, (byte) 1), 24);
    }

    @Override // java.util.Map
    public final Collection values() {
        return new ᛲᛴᛸᛴ(this, (byte) 1);
    }

    public final ᲇᲀᲀᲇ ᛶᛴᛵᲁ(Object obj, ᛳᛸᛷᛲ r5) {
        ᛷᛲᲈᛲ r4 = this.ᛴᛱᛲᛵ.ᛵᲇᛴᲇ(obj != null ? obj.hashCode() : 0, 0, obj, r5);
        return r4 == null ? this : new ᲇᲀᲀᲇ((ᛳᲀᛳᲀ) r4.ᲈᛵᲇᛶ, this.ᛲᛲᛸᲈ + (r4.ᛶᛴᛵᲁ ? 1 : 0));
    }
}
