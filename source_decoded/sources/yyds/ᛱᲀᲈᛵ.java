package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛱᲀᲈᛵ implements Comparable {
    public static final ᛴᛳᛳᛵ ᛴᛱᛲᛵ = new ᛴᛳᛳᛵ(27);
    public static final long ᛲᛲᛸᲈ = ᛴᛸᛳᛶ.ᲁᲈᛳᛸ(4611686018427387903L);
    public static final long ᲁᲈᲁᛶ = ᛴᛸᛳᛶ.ᲁᲈᛳᛸ(-4611686018427387903L);

    public static final long ᛶᛴᛵᲁ(long j, long j2) {
        long j3 = j2 / 1000000;
        long j4 = ᛴᛸᛳᛶ.ᛸᛲᛵᲁ(j, j3);
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return ᛴᛸᛳᛶ.ᲁᲈᛳᛸ(j4);
        }
        long j5 = ((j4 * 1000000) + (j2 - (j3 * 1000000))) << 1;
        int i = ᲈᲇᲀᲈ.ᛶᛴᛵᲁ;
        return j5;
    }

    public static final long ᲈᛵᲇᛶ(long j, ᛵᲀᲈᲈ r5) {
        if (j == ᛲᛲᛸᲈ) {
            return Long.MAX_VALUE;
        }
        if (j == ᲁᲈᲁᛶ) {
            return Long.MIN_VALUE;
        }
        return r5.ᛴᛱᛲᛵ.convert(j >> 1, ((((int) j) & 1) == 0 ? ᛵᲀᲈᲈ.ᛲᛲᛸᲈ : ᛵᲀᲈᲈ.ᲁᲈᲁᛶ).ᛴᛱᛲᛵ);
    }
}
