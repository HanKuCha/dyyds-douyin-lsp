package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛳᲁᛱᛸ implements ᛱᲈᲇᛳ {
    public final String ᛶᛴᛵᲁ;
    public final String ᲈᛵᲇᛶ;

    public ᛳᲁᛱᛸ(String str) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742334102245376L);
        this.ᛶᛴᛵᲁ = str;
        this.ᲈᛵᲇᛶ = ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742359872049152L);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛳᲁᛱᛸ) && this.ᛶᛴᛵᲁ.equals(((ᛳᲁᛱᛸ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder(ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-742398526754816L)), this.ᛶᛴᛵᲁ, ')');
    }

    @Override // yyds.ᛱᲈᲇᛳ
    public final String ᛶᛴᛵᲁ() {
        return this.ᛶᛴᛵᲁ;
    }

    @Override // yyds.ᛱᲈᲇᛳ
    public final String ᲈᛵᲇᛶ() {
        return this.ᲈᛵᲇᛶ;
    }
}
