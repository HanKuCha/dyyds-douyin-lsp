package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛵᛸᛴ {
    public final long ᛶᛴᛵᲁ;
    public final ᛸᲈᛲᛶ ᲈᛵᲇᛶ;

    public ᲀᛵᛸᛴ() {
        long j = ᛴᛸᛳᛶ.ᲇᛲᛲᛳ(4284900966L);
        ᛸᲈᛲᛶ r2 = new ᛸᲈᛲᛶ(0.0f, 0.0f, 0.0f, 0.0f);
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ᲀᛵᛸᛴ.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        ᲀᛵᛸᛴ r5 = (ᲀᛵᛸᛴ) obj;
        long j = r5.ᛶᛴᛵᲁ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, j) && this.ᲈᛵᲇᛶ.equals(r5.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return this.ᲈᛵᲇᛶ.hashCode() + (Long.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        return "OverscrollConfiguration(glowColor=" + ((Object) ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᛶᛴᛵᲁ)) + ", drawPadding=" + this.ᲈᛵᲇᛶ + ')';
    }
}
