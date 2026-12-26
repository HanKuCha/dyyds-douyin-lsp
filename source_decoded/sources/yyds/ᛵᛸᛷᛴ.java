package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛵᛸᛷᛴ extends ᛳᛳᲀᛵ {
    public final ᛷᛲᲁᛶ ᛲᛲᛸᲈ;
    public final ᛶᛱᛳᛵ ᛴᛱᛲᛵ;
    public final ᲀᛳᛶᲁ ᛶᛴᛵᲁ;
    public final ᛱᛲᛵᛶ ᛸᛲᛵᲁ;
    public final ᛵᛳᛴᲈ ᲁᲈᲁᛶ;
    public final ᛱᛲᛵᛶ ᲇᛲᛲᛳ;
    public final ᲁᛲᲁᲁ ᲇᛸᛵᛶ;
    public final ᛱᛲᛵᛶ ᲈᛵᲇᛶ;

    public ᛵᛸᛷᛴ(ᲀᛳᛶᲁ r1, ᛱᛲᛵᛶ r2, ᛱᛲᛵᛶ r3, ᛱᛲᛵᛶ r4, ᲁᛲᲁᲁ r5, ᛶᛱᛳᛵ r6, ᛷᛲᲁᛶ r7, ᛵᛳᛴᲈ r8) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
        this.ᛸᛲᛵᲁ = r4;
        this.ᲇᛸᛵᛶ = r5;
        this.ᛴᛱᛲᛵ = r6;
        this.ᛲᛲᛸᲈ = r7;
        this.ᲁᲈᲁᛶ = r8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛵᛸᛷᛴ)) {
            return false;
        }
        ᛵᛸᛷᛴ r3 = (ᛵᛸᛷᛴ) obj;
        return r3.ᛶᛴᛵᲁ == this.ᛶᛴᛵᲁ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲈᛵᲇᛶ, this.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲇᛲᛲᛳ, this.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛸᛲᛵᲁ, this.ᛸᛲᛵᲁ) && r3.ᲇᛸᛵᛶ.equals(this.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛴᛱᛲᛵ, this.ᛴᛱᛲᛵ) && r3.ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᲁᲈᲁᛶ, this.ᲁᲈᲁᛶ);
    }

    public final int hashCode() {
        int iHashCode = this.ᛶᛴᛵᲁ.hashCode() * 31;
        ᛱᛲᛵᛶ r2 = this.ᲈᛵᲇᛶ;
        int iHashCode2 = (iHashCode + (r2 != null ? r2.hashCode() : 0)) * 31;
        ᛱᛲᛵᛶ r3 = this.ᲇᛲᛲᛳ;
        int iHashCode3 = (iHashCode2 + (r3 != null ? r3.hashCode() : 0)) * 31;
        ᛱᛲᛵᛶ r4 = this.ᛸᛲᛵᲁ;
        return this.ᲁᲈᲁᛶ.hashCode() + ((this.ᛲᛲᛸᲈ.hashCode() + ((this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ.hashCode() + ((this.ᲇᛸᛵᛶ.ᛶᛴᛵᲁ.hashCode() + ((iHashCode3 + (r4 != null ? r4.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        return new ᛱᲈᛷᛵ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ, this.ᲇᛸᛵᛶ, this.ᛴᛱᛲᛵ, this.ᛲᛲᛸᲈ, this.ᲁᲈᲁᛶ);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        ᛱᲈᛷᛵ r3 = (ᛱᲈᛷᛵ) r2;
        r3.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r3.ᛵᲇᛴᲇ = this.ᲈᛵᲇᛶ;
        r3.ᛸᛴᲈᛳ = this.ᲇᛲᛲᛳ;
        r3.ᲈᛴᛱᲇ = this.ᛸᛲᛵᲁ;
        r3.ᛶᛱᛳᛸ = this.ᲇᛸᛵᛶ;
        r3.ᲇᲈᛷᲈ = this.ᛴᛱᛲᛵ;
        r3.ᛳᲈᲁᛲ = this.ᛲᛲᛸᲈ;
        r3.ᛲᲀᛳᛶ = this.ᲁᲈᲁᛶ;
    }
}
