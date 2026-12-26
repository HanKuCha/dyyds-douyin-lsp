package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛳᛵᲀ {
    public final long ᛶᛴᛵᲁ;
    public final ᲁᲇᛵᛶ ᲇᛲᛲᛳ;
    public final ᲀᛶᛱᛳ ᲈᛵᲇᛶ;

    public ᛵᛳᛵᲀ(long j, ᲀᛶᛱᛳ r3, ᲁᲇᛵᛶ r4) {
        this.ᛶᛴᛵᲁ = j;
        this.ᲈᛵᲇᛶ = r3;
        this.ᲇᛲᛲᛳ = r4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛵᛳᛵᲀ)) {
            return false;
        }
        ᛵᛳᛵᲀ r5 = (ᛵᛳᛵᲀ) obj;
        long j = r5.ᛶᛴᛵᲁ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, j) && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r5.ᲇᛲᛲᛳ;
    }

    public final int hashCode() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + (Long.hashCode(this.ᛶᛴᛵᲁ) * 31)) * 31);
    }

    public final String toString() {
        return "SystemPaletteInfo(seedColor=" + ᲀᛷᛳᲇ.ᛲᛲᛸᲈ(this.ᛶᛴᛵᲁ) + ", paletteStyle=" + this.ᲈᛵᲇᛶ + ", colorSpec=" + this.ᲇᛲᛲᛳ + ")";
    }
}
