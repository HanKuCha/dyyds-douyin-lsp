package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲁᲀᛲ implements ᛳᛳᛶᛸ {
    public final float ᛲᛲᛸᲈ;
    public final ᛵᛶᲈᛱ ᛴᛱᛲᛵ;

    public ᛵᲁᲀᛲ(ᛵᛶᲈᛱ r1, float f) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᲁᲀᛲ)) {
            return false;
        }
        ᛵᲁᲀᛲ r3 = (ᛵᲁᲀᛲ) obj;
        return this.ᛴᛱᛲᛵ.equals(r3.ᛴᛱᛲᛵ) && Float.compare(this.ᛲᛲᛸᲈ, r3.ᛲᛲᛸᲈ) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.ᛲᛲᛸᲈ) + (this.ᛴᛱᛲᛵ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.ᛴᛱᛲᛵ);
        sb.append(", alpha=");
        return ᲁᛸᛵᛴ.ᛲᛲᛸᲈ(sb, this.ᛲᛲᛸᲈ, ')');
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final long ᛸᛲᛵᲁ() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲀᛷᛳᲇ.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final ᛵᛶᲈᛱ ᛸᛳᛱᛷ() {
        return this.ᛴᛱᛲᛵ;
    }

    @Override // yyds.ᛳᛳᛶᛸ
    public final float ᲀᛵᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }
}
