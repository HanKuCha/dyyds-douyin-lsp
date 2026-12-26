package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛸᲈᲇ implements ᛶᲁᛵᛸ {
    public final ᛶᲁᛵᛸ ᛶᛴᛵᲁ;
    public final ᛶᲁᛵᛸ ᲈᛵᲇᛶ;

    public ᛶᛸᲈᲇ(ᛶᲁᛵᛸ r1, ᛶᲁᛵᛸ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛶᛸᲈᲇ)) {
            return false;
        }
        ᛶᛸᲈᲇ r3 = (ᛶᛸᲈᲇ) obj;
        return this.ᛶᛴᛵᲁ.equals(r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return (this.ᲈᛵᲇᛶ.hashCode() * 31) + this.ᛶᛴᛵᲁ.hashCode();
    }

    public final String toString() {
        return ᲁᛴᛸᛱ.ᛲᛴᲁᛷ(new StringBuilder("["), (String) ᛶᛴᛵᲁ("", ᛷᛴᛸᛳ.ᛸᛳᛱᛷ), ']');
    }

    @Override // yyds.ᛶᲁᛵᛸ
    public final Object ᛶᛴᛵᲁ(Object obj, ᛶᲀᲇᲁ r3) {
        return this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ.ᛶᛴᛵᲁ(obj, r3), r3);
    }

    @Override // yyds.ᛶᲁᛵᛸ
    public final boolean ᲈᛵᲇᛶ(ᲀᛸᲁᛱ r2) {
        return this.ᛶᛴᛵᲁ.ᲈᛵᲇᛶ(r2) && this.ᲈᛵᲇᛶ.ᲈᛵᲇᛶ(r2);
    }
}
