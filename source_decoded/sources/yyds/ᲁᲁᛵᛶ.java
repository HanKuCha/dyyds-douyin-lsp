package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᲁᲁᛵᛶ extends ᛳᛳᲀᛵ {
    public final long ᛶᛴᛵᲁ;

    public ᲁᲁᛵᛶ(long j) {
        this.ᛶᛴᛵᲁ = j;
    }

    public final boolean equals(Object obj) {
        ᲁᲁᛵᛶ r3 = obj instanceof ᲁᲁᛵᛶ ? (ᲁᲁᛵᛶ) obj : null;
        if (r3 == null) {
            return false;
        }
        long j = r3.ᛶᛴᛵᲁ;
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲈᛸᛷᛸ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, j);
    }

    public final int hashCode() {
        int i = ᲀᛷᛳᲇ.ᛸᛳᛱᛷ;
        return ᲁᛲᲇᛳ.ᛲᛲᛸᲈ.hashCode() + (((Long.hashCode(this.ᛶᛴᛵᲁ) * 961) + 1065353216) * 31);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛴᲈᲇᛴ r1 = ᲁᛲᲇᛳ.ᛲᛲᛸᲈ;
        ᛵᛷᛲᛱ r0 = new ᛵᛷᛲᛱ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        r0.ᛵᲇᛴᲇ = r1;
        r0.ᛸᛴᲈᛳ = 9205357640488583168L;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r3) {
        ᛵᛷᛲᛱ r4 = (ᛵᛷᛲᛱ) r3;
        r4.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        ᛴᲈᲇᛴ r2 = r4.ᛵᲇᛴᲇ;
        ᛴᲈᲇᛴ r0 = ᲁᛲᲇᛳ.ᛲᛲᛸᲈ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r2, r0)) {
            r4.ᛵᲇᛴᲇ = r0;
            ᛳᛱᛶᛸ.ᛵᛷᛶ(r4);
        }
        ᛶᛱᛱᛸ.ᲇᲈᛱᛵ(r4);
    }
}
