package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛷᛵᲈᲈ extends ᛶᛱᛴᲈ {
    public final ᛷᲇᲁᲇ ᛶᛴᛵᲁ;

    public ᛷᛵᲈᲈ(ᛷᲇᲁᲇ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-854467108409344L);
        this.ᛶᛴᛵᲁ = r3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛷᛵᲈᲈ) && this.ᛶᛴᛵᲁ.equals(((ᛷᛵᲈᲈ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-854518648016896L) + this.ᛶᛴᛵᲁ + ')';
    }
}
