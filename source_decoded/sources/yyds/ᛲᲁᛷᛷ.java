package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public interface ᛲᲁᛷᛷ extends ᛵᲇᛳᲀ {
    static void ᛵᛷᛶ(ᛲᲁᛷᛷ r12, long j, long j2, long j3, float f, ᛸᲁᛴᛵ r20, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        r12.ᛲᛴᲁᛷ(j, j4, (i & 4) != 0 ? ᛸᲁᲈᲀ(r12.ᛸᛲᛵᲁ(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? ᛷᲈᛵᛶ.ᲁᲈᛳᛸ : r20, (i & 64) != 0 ? 3 : 0);
    }

    static long ᛸᲁᲈᲀ(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static void ᲁᛳᛵᲀ(ᛲᲁᛷᛷ r2, ᲀᛴᲁ r3, float f) {
        r2.ᛶᛲᲈᲈ(r3, f, r2.ᲇᛵᲀᛷ());
    }

    static void ᲈᛴᛸᲀ(ᛲᲁᛷᛷ r7, long j, float f, ᲀᛶᲇᛳ r11) {
        r7.ᛶᛷᛷᛶ(j, f, r7.ᲇᛵᲀᛷ(), r11);
    }

    void ᛲᛴᲁᛷ(long j, long j2, long j3, float f, ᛸᲁᛴᛵ r8, int i);

    void ᛶᛲᲈᲈ(ᲀᛴᲁ r1, float f, long j);

    void ᛶᛷᛷᛶ(long j, float f, long j2, ᛸᲁᛴᛵ r6);

    default long ᛸᛲᛵᲁ() {
        return ᛸᛴᲈᛳ().ᛸᛴᲈᛳ();
    }

    ᛸᲀᲈᛷ ᛸᛴᲈᛳ();

    void ᲁᲈᛳᛸ(ᛸᛲᛲᛲ r1, long j, long j2, float f, ᛸᲁᛴᛵ r7);

    void ᲁᲈᲁᛶ(ᲀᛱᛳᛷ r1, long j);

    default long ᲇᛵᲀᛷ() {
        return ᲀᛵᛴᛶ.ᛸᛳᛶᲁ(ᛸᛴᲈᛳ().ᛸᛴᲈᛳ());
    }
}
