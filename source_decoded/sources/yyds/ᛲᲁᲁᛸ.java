package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲁᲁᛸ implements ᛸᛱᲀᲇ {
    public final ᲇᛴᛲᲇ ᛶᛴᛵᲁ;
    public Class ᲇᛲᛲᛳ;
    public int ᲈᛵᲇᛶ;

    public ᛲᲁᲁᛸ(ᲇᛴᛲᲇ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ᛲᲁᲁᛸ) {
            ᛲᲁᲁᛸ r4 = (ᛲᲁᲁᛸ) obj;
            if (this.ᲈᛵᲇᛶ == r4.ᲈᛵᲇᛶ && this.ᲇᛲᛲᛳ == r4.ᲇᛲᛲᛳ) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.ᲈᛵᲇᛶ * 31;
        Class cls = this.ᲇᛲᛲᛳ;
        return i + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.ᲈᛵᲇᛶ + "array=" + this.ᲇᛲᛲᛳ + '}';
    }

    @Override // yyds.ᛸᛱᲀᲇ
    public final void ᛶᛴᛵᲁ() {
        this.ᛶᛴᛵᲁ.ᛴᛱᛲᛵ(this);
    }
}
