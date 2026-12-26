package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛸᲈᛷᲁ extends ᛳᛳᲀᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᛸᲈᛷᲁ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛸᲈᛷᲁ) {
            return this.ᛶᛴᛵᲁ == ((ᛸᲈᛷᲁ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᛱᛷᛴᲇ r0 = new ᛱᛷᛴᲇ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r1) {
        ((ᛱᛷᛴᲇ) r1).ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
    }
}
