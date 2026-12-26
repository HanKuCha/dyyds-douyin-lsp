package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᲁᛲᛵ {
    public final long ᛶᛴᛵᲁ;

    public static final float ᛶᛴᛵᲁ(long j) {
        return Math.min(Float.intBitsToFloat((int) ((j >> 32) & 2147483647L)), Float.intBitsToFloat((int) (j & 2147483647L)));
    }

    public static String ᲇᛲᛲᛳ(long j) {
        if (j == 9205357640488583168L) {
            return "Size.Unspecified";
        }
        return "Size(" + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(Float.intBitsToFloat((int) (j >> 32))) + ", " + ᛸᛴᛷᛷ.ᲁᛵᛵᛶ(Float.intBitsToFloat((int) (j & 4294967295L))) + ')';
    }

    public static final boolean ᲈᛵᲇᛶ(long j) {
        return (j == 9205357640488583168L) | (Float.intBitsToFloat((int) (j >> 32)) <= 0.0f) | (Float.intBitsToFloat((int) (j & 4294967295L)) <= 0.0f);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛶᲁᛲᛵ) {
            return this.ᛶᛴᛵᲁ == ((ᛶᲁᛲᛵ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return ᲇᛲᛲᛳ(this.ᛶᛴᛵᲁ);
    }
}
