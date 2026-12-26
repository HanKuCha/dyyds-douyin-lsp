package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᛳᛷᛴ {
    public final float ᛶᛴᛵᲁ;

    public ᲈᛳᛷᛴ(float f) {
        this.ᛶᛴᛵᲁ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᲈᛳᛷᛴ) && Float.compare(this.ᛶᛴᛵᲁ, ((ᲈᛳᛷᛴ) obj).ᛶᛴᛵᲁ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(new StringBuilder("Horizontal(bias="), this.ᛶᛴᛵᲁ, ')');
    }
}
