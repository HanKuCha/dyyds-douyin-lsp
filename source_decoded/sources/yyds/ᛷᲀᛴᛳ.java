package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᲀᛴᛳ extends ᛱᲈᛳᛲ {
    public final ᛸᛷᛶᲈ ᛶᛲᲁᲀ;
    public final ᲀᛱᛳᛷ ᲁᛱᲇᛳ;

    public ᛷᲀᛴᛳ(ᛸᛷᛶᲈ r2) {
        ᲀᛱᛳᛷ r0;
        this.ᛶᛲᲁᲀ = r2;
        if (ᛶᛸᛵᛶ.ᛲᲀᛳᛶ(r2)) {
            r0 = null;
        } else {
            r0 = ᛷᛲᛳᛷ.ᛶᛴᛵᲁ();
            ᲀᛱᛳᛷ.ᲈᛵᲇᛶ(r0, r2);
        }
        this.ᲁᛱᲇᛳ = r0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ᛷᲀᛴᛳ) {
            return this.ᛶᛲᲁᲀ.equals(((ᛷᲀᛴᛳ) obj).ᛶᛲᲁᲀ);
        }
        return false;
    }

    public final int hashCode() {
        return this.ᛶᛲᲁᲀ.hashCode();
    }

    @Override // yyds.ᛱᲈᛳᛲ
    public final ᲀᛸᛱᲇ ᛶᛲᲁᲀ() {
        ᛸᛷᛶᲈ r4 = this.ᛶᛲᲁᲀ;
        return new ᲀᛸᛱᲇ(r4.ᛶᛴᛵᲁ, r4.ᲈᛵᲇᛶ, r4.ᲇᛲᛲᛳ, r4.ᛸᛲᛵᲁ);
    }
}
