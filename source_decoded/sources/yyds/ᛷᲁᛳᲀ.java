package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁᛳᲀ {
    public final Object ᛶᛴᛵᲁ;
    public final ᲈᛴᛳᛸ ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛷᲁᛳᲀ) {
            ᛷᲁᛳᲀ r5 = (ᛷᲁᛳᲀ) obj;
            return this.ᛶᛴᛵᲁ.equals(r5.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    public final String toString() {
        return "NativePreview(module=" + this.ᛶᛴᛵᲁ + ", show=" + this.ᲈᛵᲇᛶ + ')';
    }

    public ᛷᲁᛳᲀ(Object obj, ᲈᛴᛳᛸ r4) {
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r4;
    }
}
