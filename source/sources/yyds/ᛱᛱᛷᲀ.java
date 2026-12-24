package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final class ᛱᛱᛷᲀ {
    public final ᲇᛳᛳ ᛶᛴᛵᲁ;
    public final int ᛸᛲᛵᲁ;
    public final String ᲇᛲᛲᛳ;
    public final String ᲇᛸᛵᛶ;
    public final String ᲈᛵᲇᛶ;

    public ᛱᛱᛷᲀ(ᲇᛳᛳ r3) {
        ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-365111419604992L);
        this.ᛶᛴᛵᲁ = r3;
        String str = r3.ᛶᛴᛵᲁ;
        this.ᲈᛵᲇᛶ = str;
        this.ᲇᛲᛲᛳ = r3.ᲈᛵᲇᛶ;
        int i = r3.ᲇᛲᛲᛳ;
        this.ᛸᛲᛵᲁ = i;
        this.ᲇᛸᛵᛶ = str + '#' + i;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ᛱᛱᛷᲀ) && this.ᛶᛴᛵᲁ.equals(((ᛱᛱᛷᲀ) obj).ᛶᛴᛵᲁ);
        }
        return true;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-365145779343360L) + this.ᛶᛴᛵᲁ + ')';
    }
}
