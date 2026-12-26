package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛳᲈᛴ {
    public final int ᛶᛴᛵᲁ;
    public final Object ᲈᛵᲇᛶ;

    public ᛲᛳᲈᛴ(int i, Object obj) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛲᛳᲈᛴ)) {
            return false;
        }
        ᛲᛳᲈᛴ r5 = (ᛲᛳᲈᛴ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.ᛶᛴᛵᲁ) * 31;
        Object obj = this.ᲈᛵᲇᛶ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.ᛶᛴᛵᲁ + ", value=" + this.ᲈᛵᲇᛶ + ')';
    }
}
