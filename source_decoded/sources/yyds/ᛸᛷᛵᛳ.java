package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛸᛷᛵᛳ {
    public static final long ᛶᛴᛵᲁ = ᛶᛴᛵᲁ(Float.NaN, Float.NaN);
    public static final /* synthetic */ int ᲈᛵᲇᛶ = 0;

    public static long ᛶᛴᛵᲁ(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public static String ᲈᛵᲇᛶ(long j) {
        return "InlineDensity(density=" + Float.intBitsToFloat((int) (j >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j & 4294967295L)) + ')';
    }
}
