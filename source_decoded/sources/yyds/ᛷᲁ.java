package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲁ {
    public static final float ᛸᛲᛵᲁ;
    public static final float ᲇᛲᛲᛳ;
    public static final float ᲈᛵᲇᛶ;
    public final float ᛶᛴᛵᲁ;

    static {
        ᛶᛴᛵᲁ(0.0f);
        ᛶᛴᛵᲁ(0.5f);
        ᲈᛵᲇᛶ = 0.5f;
        ᛶᛴᛵᲁ(-1.0f);
        ᲇᛲᛲᛳ = -1.0f;
        ᛶᛴᛵᲁ(1.0f);
        ᛸᛲᛵᲁ = 1.0f;
    }

    public static void ᛶᛴᛵᲁ(float f) {
        if ((0.0f > f || f > 1.0f) && f != -1.0f) {
            ᛲᛶᲈᛳ.ᲈᛵᲇᛶ("topRatio should be in [0..1] range or -1");
        }
    }

    public static String ᲈᛵᲇᛶ(float f) {
        if (f == 0.0f) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f == ᲈᛵᲇᛶ) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f == ᲇᛲᛲᛳ) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        if (f == ᛸᛲᛵᲁ) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        return "LineHeightStyle.Alignment(topPercentage = " + f + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛷᲁ) {
            return Float.compare(this.ᛶᛴᛵᲁ, ((ᛷᲁ) obj).ᛶᛴᛵᲁ) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ);
    }
}
