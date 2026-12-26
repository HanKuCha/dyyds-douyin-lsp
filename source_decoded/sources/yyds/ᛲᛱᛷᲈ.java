package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᛷᲈ {
    public int ᛶᛴᛵᲁ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᛲᛱᛷᲈ) && this.ᛶᛴᛵᲁ == ((ᛲᛱᛷᲈ) obj).ᛶᛴᛵᲁ;
    }

    public final int hashCode() {
        return Integer.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return ᲁᛸᛵᛴ.ᲁᲈᲁᛶ(new StringBuilder("DeltaCounter(count="), this.ᛶᛴᛵᲁ, ')');
    }
}
