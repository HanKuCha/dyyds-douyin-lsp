package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲇᛱᛷ {
    public final ᛳᛸᛶᛶ ᛶᛴᛵᲁ;
    public final ᛳᛸᛶᛶ ᛸᛲᛵᲁ;
    public final ᛳᛸᛶᛶ ᲇᛲᛲᛳ;
    public final ᛳᛸᛶᛶ ᲈᛵᲇᛶ;

    public ᲈᲇᛱᛷ(ᛳᛸᛶᛶ r1, ᛳᛸᛶᛶ r2, ᛳᛸᛶᛶ r3, ᛳᛸᛶᛶ r4) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ᲈᲇᛱᛷ)) {
            return false;
        }
        ᲈᲇᛱᛷ r5 = (ᲈᲇᛱᛷ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r5.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r5.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ);
    }

    public final int hashCode() {
        ᛳᛸᛶᛶ r1 = this.ᛶᛴᛵᲁ;
        int iHashCode = (r1 != null ? r1.hashCode() : 0) * 31;
        ᛳᛸᛶᛶ r2 = this.ᲈᛵᲇᛶ;
        int iHashCode2 = (iHashCode + (r2 != null ? r2.hashCode() : 0)) * 31;
        ᛳᛸᛶᛶ r3 = this.ᲇᛲᛲᛳ;
        int iHashCode3 = (iHashCode2 + (r3 != null ? r3.hashCode() : 0)) * 31;
        ᛳᛸᛶᛶ r4 = this.ᛸᛲᛵᲁ;
        return iHashCode3 + (r4 != null ? r4.hashCode() : 0);
    }
}
