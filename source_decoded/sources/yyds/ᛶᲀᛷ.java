package yyds;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲀᛷ implements Map, ᛸᛱᛳᛸ {
    public ᛴᛸ ᛲᛲᛸᲈ;
    public final ᛴᲀᛶᛷ ᛴᛱᛲᛵ;
    public ᛲᲇᲀ ᛸᛳᛱᛷ;
    public ᛴᛸ ᲁᲈᲁᛶ;

    public ᛶᲀᛷ(ᛴᲀᛶᛷ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.ᛴᛱᛲᛵ.ᲇᛲᛲᛳ(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        ᛴᛸ r0 = this.ᛲᛲᛸᲈ;
        if (r0 != null) {
            return r0;
        }
        ᛴᛸ r1 = new ᛴᛸ(this.ᛴᛱᛲᛵ, (byte) 0);
        this.ᛲᛲᛸᲈ = r1;
        return r1;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛶᲀᛷ.class != obj.getClass()) {
            return false;
        }
        return this.ᛴᛱᛲᛵ.equals(((ᛶᲀᛷ) obj).ᛴᛱᛲᛵ);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.ᛴᛱᛲᛵ.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.ᛴᛱᛲᛵ.ᛸᛳᛱᛷ();
    }

    @Override // java.util.Map
    public final Set keySet() {
        ᛴᛸ r0 = this.ᲁᲈᲁᛶ;
        if (r0 != null) {
            return r0;
        }
        ᛴᛸ r1 = new ᛴᛸ(this.ᛴᛱᛲᛵ, (byte) 1);
        this.ᲁᲈᲁᛶ = r1;
        return r1;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.ᛴᛱᛲᛵ.ᲇᛸᛵᛶ;
    }

    public final String toString() {
        return this.ᛴᛱᛲᛵ.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        ᛲᲇᲀ r0 = this.ᛸᛳᛱᛷ;
        if (r0 != null) {
            return r0;
        }
        ᛲᲇᲀ r1 = new ᛲᲇᲀ(this.ᛴᛱᛲᛵ);
        this.ᛸᛳᛱᛷ = r1;
        return r1;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
