package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛶᲀᛳ {
    public final float ᛶᛴᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final float ᲈᛵᲇᛶ;

    public ᛸᛶᲀᛳ(float f, float f2, float f3) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
    }

    public static long ᛶᛴᛵᲁ(ᛸᛶᲀᛳ r7) {
        float f = ((r7.ᛶᛴᛵᲁ % 360.0f) + 360.0f) % 360.0f;
        float f2 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(r7.ᲈᛵᲇᛶ / 100.0f, 0.0f, 1.0f);
        float f3 = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ(r7.ᲇᛲᛲᛳ / 100.0f, 0.0f, 1.0f);
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        ᲁᛴᲇᲈ r3 = ᲇᛲᲀᲇ.ᲇᛸᛵᛶ;
        if (0.0f > f || f > 360.0f || 0.0f > f2 || f2 > 1.0f || 0.0f > f3 || f3 > 1.0f) {
            ᲀᲀᲀᛴ.ᛶᛴᛵᲁ("HSV (" + f + ", " + f2 + ", " + f3 + ") must be in range (0..360, 0..1, 0..1)");
        }
        return ᛴᛸᛳᛶ.ᛶᛴᛵᲁ(ᛷᛴᛱᲀ.ᛵᲇᛴᲇ(f, f2, f3, 5), ᛷᛴᛱᲀ.ᛵᲇᛴᲇ(f, f2, f3, 3), ᛷᛴᛱᲀ.ᛵᲇᛴᲇ(f, f2, f3, 1), 1.0f, r3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛶᲀᛳ)) {
            return false;
        }
        ᛸᛶᲀᛳ r5 = (ᛸᛶᲀᛳ) obj;
        return Float.compare(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) == 0 && Float.compare(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) == 0 && Float.compare(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᲇᛲᛲᛳ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31);
    }

    public final String toString() {
        return "Hsv(h=" + this.ᛶᛴᛵᲁ + ", s=" + this.ᲈᛵᲇᛶ + ", v=" + this.ᲇᛲᛲᛳ + ")";
    }
}
