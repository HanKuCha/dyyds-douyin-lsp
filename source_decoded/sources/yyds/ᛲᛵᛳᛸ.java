package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛵᛳᛸ {
    public static final long ᲈᛵᲇᛶ = 4539628425446424576L;
    public final long ᛶᛴᛵᲁ;

    public static final boolean ᛶᛴᛵᲁ(long j, long j2) {
        return j == j2;
    }

    public static String ᲈᛵᲇᛶ(long j) {
        return "TransformOrigin(packedValue=" + j + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛲᛵᛳᛸ) {
            return this.ᛶᛴᛵᲁ == ((ᛲᛵᛳᛸ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ);
    }
}
