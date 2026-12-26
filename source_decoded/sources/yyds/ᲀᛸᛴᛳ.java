package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᲀᛸᛴᛳ extends ᛳᛳᲀᛵ {
    public final ᲀᛸᲁᛱ ᛶᛴᛵᲁ;

    public ᲀᛸᛴᛳ(ᲀᛸᲁᛱ r1) {
        this.ᛶᛴᛵᲁ = r1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᲀᛸᛴᛳ) {
            return this.ᛶᛴᛵᲁ == ((ᲀᛸᛴᛳ) obj).ᛶᛴᛵᲁ;
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛴᛵᲁ.hashCode();
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᲇᲇᛸ r0 = new ᲇᲇᛸ();
        r0.ᲈᛶᛱᛳ = this.ᛶᛴᛵᲁ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r2) {
        ᛴᛶᛴᲀ r3;
        ᲇᲇᛸ r4 = (ᲇᲇᛸ) r2;
        ᲀᛸᲁᛱ r1 = this.ᛶᛴᛵᲁ;
        r4.ᲈᛶᛱᛳ = r1;
        if (!r4.ᛴᛱᛲᛵ.ᲁᛵᲀᛵ || (r3 = ᛴᛵᲈᛷ.ᛶᛲᲁᲀ(r4, 2).ᲈᛶᛱᛳ) == null) {
            return;
        }
        r3.ᛶᲈᛴ(r1, true);
    }
}
