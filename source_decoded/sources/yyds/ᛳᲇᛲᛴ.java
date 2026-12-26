package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᲇᛲᛴ {
    public final long ᛶᛴᛵᲁ;
    public final long ᛸᛲᛵᲁ;
    public final long ᲇᛲᛲᛳ;
    public final long ᲈᛵᲇᛶ;

    public ᛳᲇᛲᛴ(long j, long j2, long j3, long j4) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
        this.ᲇᛲᛲᛳ = j3;
        this.ᛸᛲᛵᲁ = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛳᲇᛲᛴ)) {
            return false;
        }
        ᛳᲇᛲᛴ r8 = (ᛳᲇᛲᛴ) obj;
        long j = r8.ᛶᛴᛵᲁ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, j) && ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r8.ᲈᛵᲇᛶ) && ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r8.ᲇᛲᛲᛳ) && ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r8.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return Long.hashCode(this.ᛸᛲᛵᲁ) + ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(Long.hashCode(this.ᛶᛴᛵᲁ) * 31, 31, this.ᲈᛵᲇᛶ), 31, this.ᲇᛲᛲᛳ);
    }

    public final String toString() {
        return "ButtonColors(color=" + ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᛶᛴᛵᲁ) + ", disabledColor=" + ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᲈᛵᲇᛶ) + ", contentColor=" + ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᲇᛲᛲᛳ) + ", disabledContentColor=" + ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᛸᛲᛵᲁ) + ")";
    }
}
