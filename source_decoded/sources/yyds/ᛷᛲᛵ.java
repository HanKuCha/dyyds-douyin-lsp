package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛷᛲᛵ extends ᛳᛳᲀᛵ {
    public final ᛶᛵᲁᛵ ᛶᛴᛵᲁ;
    public final ᲁᛸᲁᛸ ᲈᛵᲇᛶ;

    public ᛷᛲᛵ(ᛶᛵᲁᛵ r1, ᲁᛸᲁᛸ r2) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛷᛲᛵ)) {
            return false;
        }
        ᛷᛲᛵ r3 = (ᛷᛲᛵ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && this.ᲈᛵᲇᛶ.equals(r3.ᲈᛵᲇᛶ);
    }

    public final int hashCode() {
        return this.ᲈᛵᲇᛶ.hashCode() + (this.ᛶᛴᛵᲁ.hashCode() * 31);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛳᲈᲀᛳ r2 = this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ);
        ᲈᛴᲁᲀ r0 = new ᲈᛴᲁᲀ();
        r0.ᛸᛴᲈᛳ = r2;
        r0.ᛸᛸᛶᲈ(r2);
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        ᲈᛴᲁᲀ r3 = (ᲈᛴᲁᲀ) r2;
        ᛳᲈᲀᛳ r1 = this.ᲈᛵᲇᛶ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ);
        r3.ᛲᛸᛱᛷ(r3.ᛸᛴᲈᛳ);
        r3.ᛸᛴᲈᛳ = r1;
        r3.ᛸᛸᛶᲈ(r1);
    }
}
