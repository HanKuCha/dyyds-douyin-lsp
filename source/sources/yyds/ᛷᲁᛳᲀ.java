package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᲁᛳᲀ {
    public final Object ᛶᛴᛵᲁ;
    public final ᲈᛴᛳᛸ ᲈᛵᲇᛶ;

    public ᛷᲁᛳᲀ(Object obj, ᲈᛴᛳᛸ r4) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705414563368960L);
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705444628140032L);
        this.ᛶᛴᛵᲁ = obj;
        this.ᲈᛵᲇᛶ = r4;
    }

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
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705517642584064L) + this.ᛶᛴᛵᲁ + ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-705612131864576L) + this.ᲈᛵᲇᛶ + ')';
    }
}
