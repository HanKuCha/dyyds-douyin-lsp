package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛵᲀᛳᛵ {
    public static final long[] ᛶᛴᛵᲁ = {-9187201950435737345L, -1};

    static {
        new ᛴᲀᛶᛷ(0);
    }

    public static final int ᛶᛴᛵᲁ(int i) {
        if (i == 7) {
            return 6;
        }
        return i - (i / 8);
    }

    public static final int ᛸᛲᛵᲁ(int i) {
        if (i == 7) {
            return 8;
        }
        return ((i - 1) / 7) + i;
    }

    public static final int ᲇᛲᛲᛳ(int i) {
        if (i > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i);
        }
        return 0;
    }

    public static final int ᲈᛵᲇᛶ(int i) {
        if (i == 0) {
            return 6;
        }
        return (i << 1) + 1;
    }
}
