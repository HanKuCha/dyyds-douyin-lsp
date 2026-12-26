package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛴᲈᛶ {
    public final long ᛶᛴᛵᲁ;

    public static final boolean ᛶᛴᛵᲁ(long j, long j2) {
        return j == j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛲᛴᲈᛶ) {
            return this.ᛶᛴᛵᲁ == ((ᛲᛴᲈᛶ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        long j = this.ᛶᛴᛵᲁ;
        if (ᛶᛴᛵᲁ(j, 0L)) {
            return "Unspecified";
        }
        if (ᛶᛴᛵᲁ(j, 4294967296L)) {
            return "Sp";
        }
        return ᛶᛴᛵᲁ(j, 8589934592L) ? "Em" : "Invalid";
    }
}
