package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛱᛴᛲᲁ extends ᛳᛳᲀᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᛱᛴᛲᲁ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛱᛴᛲᲁ) {
            return this.ᛶᛴᛵᲁ == ((ᛱᛴᛲᲁ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᲇᛳᲈᲀ r1 = ᛳᲁᛲᲁ.ᲇᛲᛲᛳ;
        ᲁᲇᛲᛳ r0 = new ᲁᲇᛲᛳ();
        r0.ᛸᛴᲈᛳ = r1;
        r0.ᲈᛴᛱᲇ = this.ᛶᛴᛵᲁ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        ᲁᲇᛲᛳ r3 = (ᲁᲇᛲᛳ) r2;
        ᲀᛸᲁᛱ r0 = r3.ᲈᛴᛱᲇ;
        ᲀᛸᲁᛱ r1 = this.ᛶᛴᛵᲁ;
        if (r0 != r1) {
            r3.ᲈᛴᛱᲇ = r1;
            ᛷᛷᛴᛵ r4 = r3.ᛶᛱᛳᛸ;
            if (r4 != null) {
                ᛸᛵᲈᲇ r5 = (ᛸᛵᲈᲇ) r1.ᲁᲈᲁᛶ(r4);
                if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r5, r3.ᛸᛴᲈᛳ)) {
                    return;
                }
                r3.ᛸᛴᲈᛳ = r5;
                r3.ᛲᛸᛱᛷ();
            }
        }
    }
}
