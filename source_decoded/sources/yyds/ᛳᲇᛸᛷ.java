package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛸᛷ {
    public final long ᛶᛴᛵᲁ;

    public final boolean equals(Object obj) {
        if (obj instanceof ᛳᲇᛸᛷ) {
            return this.ᛶᛴᛵᲁ == ((ᛳᲇᛸᛷ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        long j = this.ᛶᛴᛵᲁ;
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) ᛴᛶᛵᛲ.ᲇᛲᛲᛳ(Float.intBitsToFloat((int) (j >> 32)))) + ", " + ((Object) ᛴᛶᛵᛲ.ᲇᛲᛲᛳ(Float.intBitsToFloat((int) (j & 4294967295L)))) + ')';
    }
}
