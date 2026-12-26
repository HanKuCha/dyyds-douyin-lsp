package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲀᛴᛱᲈ {
    public static final ᲀᛴᛱᲈ ᲇᛲᛲᛳ = new ᲀᛴᛱᲈ(ᛴᛸᛳᛶ.ᲁᛱᲇᛳ(0), ᛴᛸᛳᛶ.ᲁᛱᲇᛳ(0));
    public final long ᛶᛴᛵᲁ;
    public final long ᲈᛵᲇᛶ;

    public ᲀᛴᛱᲈ(long j, long j2) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᲀᛴᛱᲈ)) {
            return false;
        }
        ᲀᛴᛱᲈ r8 = (ᲀᛴᛱᲈ) obj;
        return ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r8.ᛶᛴᛵᲁ) && ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r8.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        ᛲᛴᲈᛶ[] r0 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
        return Long.hashCode(this.ᲈᛵᲇᛶ) + (Long.hashCode(this.ᛶᛴᛵᲁ) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) ᛲᛲᛳᛸ.ᛸᛲᛵᲁ(this.ᛶᛴᛵᲁ)) + ", restLine=" + ((Object) ᛲᛲᛳᛸ.ᛸᛲᛵᲁ(this.ᲈᛵᲇᛶ)) + ')';
    }
}
