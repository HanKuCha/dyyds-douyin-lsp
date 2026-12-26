package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛳᛴ {
    public ᛵᲇᛳᲀ ᛶᛴᛵᲁ;
    public long ᛸᛲᛵᲁ;
    public ᛱᲀᛱᲈ ᲇᛲᛲᛳ;
    public ᲀᲈᲈᲁ ᲈᛵᲇᛶ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛳᛳᛴ) {
            ᛳᛳᛴ r6 = (ᛳᛳᛴ) obj;
            return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r6.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ == r6.ᲈᛵᲇᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r6.ᲇᛲᛲᛳ) && this.ᛸᛲᛵᲁ == r6.ᛸᛲᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛸᛲᛵᲁ) + ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.ᛶᛴᛵᲁ + ", layoutDirection=" + this.ᲈᛵᲇᛶ + ", canvas=" + this.ᲇᛲᛲᛳ + ", size=" + ((Object) ᛶᲁᛲᛵ.ᲇᛲᛲᛳ(this.ᛸᛲᛵᲁ)) + ')';
    }
}
