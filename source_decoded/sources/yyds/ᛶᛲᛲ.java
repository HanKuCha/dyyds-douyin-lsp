package yyds;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛲ implements Map.Entry, ᛸᛱᛳᛸ {
    public final int ᛲᛲᛸᲈ;
    public final ᛴᲈᛱᛷ ᛴᛱᛲᛵ;
    public final int ᲁᲈᲁᛶ;

    public ᛶᛲᛲ(ᛴᲈᛱᛷ r1, int i) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = i;
        this.ᲁᲈᲁᛶ = r1.ᛶᛲᲁᲀ;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(entry.getKey(), getKey()) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        ᛶᛴᛵᲁ();
        return this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ[this.ᛲᛲᛸᲈ];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        ᛶᛴᛵᲁ();
        return this.ᛴᛱᛲᛵ.ᛲᛲᛸᲈ[this.ᛲᛲᛸᲈ];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        ᛶᛴᛵᲁ();
        ᛴᲈᛱᛷ r0 = this.ᛴᛱᛲᛵ;
        r0.ᲇᛲᛲᛳ();
        Object[] objArr = r0.ᛲᛲᛸᲈ;
        if (objArr == null) {
            int length = r0.ᛴᛱᛲᛵ.length;
            if (length < 0) {
                ᛱᛶᲁᛸ.ᛸᛳᛱᛷ("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            r0.ᛲᛲᛸᲈ = objArr;
        }
        int i = this.ᛲᛲᛸᲈ;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }

    public final void ᛶᛴᛵᲁ() {
        if (this.ᛴᛱᛲᛵ.ᛶᛲᲁᲀ != this.ᲁᲈᲁᛶ) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }
}
