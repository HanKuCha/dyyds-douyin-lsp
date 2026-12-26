package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᲈᛲᛶ implements ᲇᛱᛷᛵ {
    public final float ᛶᛴᛵᲁ;
    public final float ᛸᛲᛵᲁ;
    public final float ᲇᛲᛲᛳ;
    public final float ᲈᛵᲇᛶ;

    public ᛸᲈᛲᛶ(float f, float f2, float f3, float f4) {
        this.ᛶᛴᛵᲁ = f;
        this.ᲈᛵᲇᛶ = f2;
        this.ᲇᛲᛲᛳ = f3;
        this.ᛸᛲᛵᲁ = f4;
        if (!((f >= 0.0f) & (f2 >= 0.0f) & (f3 >= 0.0f)) || !(f4 >= 0.0f)) {
            ᛲᛱᛴᛵ.ᛶᛴᛵᲁ("Padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛸᲈᛲᛶ)) {
            return false;
        }
        ᛸᲈᛲᛶ r3 = (ᛸᲈᛲᛶ) obj;
        return ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, r3.ᲇᛲᛲᛳ) && ᛴᛶᛵᛲ.ᲈᛵᲇᛶ(this.ᛸᛲᛵᲁ, r3.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛸᛲᛵᲁ) + ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲇᛲᛲᛳ, ᲁᛸᛵᛴ.ᲈᛵᲇᛶ(this.ᲈᛵᲇᛶ, Float.hashCode(this.ᛶᛴᛵᲁ) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) ᛴᛶᛵᛲ.ᲇᛲᛲᛳ(this.ᛶᛴᛵᲁ)) + ", top=" + ((Object) ᛴᛶᛵᛲ.ᲇᛲᛲᛳ(this.ᲈᛵᲇᛶ)) + ", end=" + ((Object) ᛴᛶᛵᛲ.ᲇᛲᛲᛳ(this.ᲇᛲᛲᛳ)) + ", bottom=" + ((Object) ᛴᛶᛵᛲ.ᲇᛲᛲᛳ(this.ᛸᛲᛵᲁ)) + ')';
    }
}
