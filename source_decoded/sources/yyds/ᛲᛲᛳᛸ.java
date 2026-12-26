package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛲᛳᛸ {
    public final long ᛶᛴᛵᲁ;
    public static final ᛲᛴᲈᛶ[] ᲈᛵᲇᛶ = {new ᛲᛴᲈᛶ(0), new ᛲᛴᲈᛶ(4294967296L), new ᛲᛴᲈᛶ(8589934592L)};
    public static final long ᲇᛲᛲᛳ = ᛴᛸᛳᛶ.ᲁᛵᲀᛵ(0, Float.NaN);

    public /* synthetic */ ᛲᛲᛳᛸ(long j) {
        this.ᛶᛴᛵᲁ = j;
    }

    public static final boolean ᛶᛴᛵᲁ(long j, long j2) {
        return j == j2;
    }

    public static String ᛸᛲᛵᲁ(long j) {
        long j2 = ᲈᛵᲇᛶ(j);
        if (ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j2, 0L)) {
            return "Unspecified";
        }
        if (ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j2, 4294967296L)) {
            return ᲇᛲᛲᛳ(j) + ".sp";
        }
        if (!ᛲᛴᲈᛶ.ᛶᛴᛵᲁ(j2, 8589934592L)) {
            return "Invalid";
        }
        return ᲇᛲᛲᛳ(j) + ".em";
    }

    public static final float ᲇᛲᛲᛳ(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final long ᲈᛵᲇᛶ(long j) {
        return ᲈᛵᲇᛶ[(int) ((j & 1095216660480L) >>> 32)].ᛶᛴᛵᲁ;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛲᛲᛳᛸ) {
            return this.ᛶᛴᛵᲁ == ((ᛲᛲᛳᛸ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return ᛸᛲᛵᲁ(this.ᛶᛴᛵᲁ);
    }
}
