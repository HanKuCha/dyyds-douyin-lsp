package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛶᛵᛲ implements Comparable {
    public final float ᛴᛱᛲᛵ;

    public static int ᛶᛴᛵᲁ(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    public static String ᲇᛲᛲᛳ(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    public static final boolean ᲈᛵᲇᛶ(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, ((ᛴᛶᛵᛲ) obj).ᛴᛱᛲᛵ);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛴᛶᛵᛲ) {
            return Float.compare(this.ᛴᛱᛲᛵ, ((ᛴᛶᛵᛲ) obj).ᛴᛱᛲᛵ) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛴᛱᛲᛵ);
    }

    public final String toString() {
        return ᲇᛲᛲᛳ(this.ᛴᛱᛲᛵ);
    }
}
