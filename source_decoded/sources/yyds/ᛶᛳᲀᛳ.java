package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛳᲀᛳ {
    public static final ᲈᲇᛱᲈ ᛶᛴᛵᲁ;

    static {
        ᲈᲇᛱᲈ r0 = new ᲈᲇᛱᲈ("xn--".getBytes(ᛱᛶᛵᛷ.ᛶᛴᛵᲁ));
        r0.ᲁᲈᲁᛶ = "xn--";
        ᛶᛴᛵᲁ = r0;
    }

    public static int ᛶᛴᛵᲁ(int i, int i2, boolean z) {
        int i3 = z ? i / 700 : i / 2;
        int i4 = (i3 / i2) + i3;
        int i5 = 0;
        while (i4 > 455) {
            i4 /= 35;
            i5 += 36;
        }
        return ((i4 * 36) / (i4 + 38)) + i5;
    }

    public static int ᲈᛵᲇᛶ(int i) {
        if (i < 26) {
            return i + 97;
        }
        if (i < 36) {
            return i + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i).toString());
    }
}
