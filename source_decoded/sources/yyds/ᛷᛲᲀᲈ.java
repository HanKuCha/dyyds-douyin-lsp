package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛲᲀᲈ implements ᲀᛷᛱᛵ {
    public final float ᛶᛴᛵᲁ;

    public ᛷᛲᲀᲈ(float f) {
        this.ᛶᛴᛵᲁ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ᛷᛲᲀᲈ) && Float.compare(this.ᛶᛴᛵᲁ, ((ᛷᛲᲀᲈ) obj).ᛶᛴᛵᲁ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛶᛴᛵᲁ);
    }

    public final String toString() {
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(new StringBuilder("LinearFontScaleConverter(fontScale="), this.ᛶᛴᛵᲁ, ')');
    }

    @Override // yyds.ᲀᛷᛱᛵ
    public final float ᛶᛴᛵᲁ(float f) {
        return f / this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᲀᛷᛱᛵ
    public final float ᲈᛵᲇᛶ(float f) {
        return f * this.ᛶᛴᛵᲁ;
    }
}
