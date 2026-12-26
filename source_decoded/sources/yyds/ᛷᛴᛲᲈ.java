package yyds;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᛲᲈ implements Map.Entry, ᛸᛱᛳᛸ {
    public final ᲁᛶᲁᛳ ᛲᛲᛸᲈ;
    public final ᛷᛵᲇᛶ ᛴᛱᛲᛵ;
    public ᛷᛴᛲᲈ ᛸᛳᛱᛷ;
    public boolean ᲀᛵᛵᲁ;
    public ᛷᛴᛲᲈ ᲁᲈᲁᛶ;

    public ᛷᛴᛲᲈ(ᛷᛵᲇᛶ r1, ᲁᛶᲁᛳ r2) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = r2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛷᛴᛲᲈ) {
            ᛷᛴᛲᲈ r5 = (ᛷᛴᛲᲈ) obj;
            return this.ᛴᛱᛲᛵ.equals(r5.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ == r5.ᛲᛲᛸᲈ;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.ᛲᛲᛸᲈ.hashCode() + (this.ᛴᛱᛲᛵ.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.ᛴᛱᛲᛵ + ", value=" + this.ᛲᛲᛸᲈ + ")";
    }
}
