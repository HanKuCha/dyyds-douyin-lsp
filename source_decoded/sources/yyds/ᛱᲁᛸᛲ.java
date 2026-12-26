package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛸᛲ extends ᛳᛳᲀᛵ {
    public static final ᲀᛴᲀᲀ ᛸᛲᛵᲁ = new ᲀᛴᲀᲀ((byte) 13);
    public final ᛷᛸᛱ ᛶᛴᛵᲁ;
    public final ᛱᲀᛶᲁ ᲇᛲᛲᛳ;
    public final ᛱᲀᛶᲁ ᲈᛵᲇᛶ;

    public ᛱᲁᛸᛲ(ᛷᛸᛱ r1, ᛱᲀᛶᲁ r2, ᛱᲀᛶᲁ r3) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = r3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛱᲁᛸᛲ.class != obj.getClass()) {
            return false;
        }
        ᛱᲁᛸᛲ r4 = (ᛱᲁᛸᛲ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r4.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r4.ᲈᛵᲇᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r4.ᲇᛲᛲᛳ);
    }

    public final int hashCode() {
        return ((this.ᲇᛲᛲᛳ.hashCode() + ((this.ᲈᛵᲇᛶ.hashCode() + ((((((ᲁᛸᛵᛴ.ᛸᛴᲈᛳ(2) + (this.ᛶᛴᛵᲁ.hashCode() * 31)) * 31) + 1231) * 961) + 1237) * 31)) * 31)) * 31) + 1237;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        ᲁᲁᲀᛶ r0 = new ᲁᲁᲀᛶ();
        r0.ᛸᛴᲈᛳ = 2;
        r0.ᲈᛴᛱᲇ = ᛸᛲᛵᲁ;
        r0.ᛶᛱᛳᛸ = true;
        r0.ᛷᲀᛴᛱ = 9205357640488583168L;
        r0.ᲇᛱᲈᛵ = 0L;
        r0.ᲁᛳᛵᲀ = this.ᛶᛴᛵᲁ;
        r0.ᛶᛵ = 2;
        r0.ᛴᛸᲁᛷ = this.ᲈᛵᲇᛶ;
        r0.ᛳᲁᲇ = this.ᲇᛲᛲᛳ;
        return r0;
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r6) {
        boolean z;
        ᲁᲁᲀᛶ r7 = (ᲁᲁᲀᛶ) r6;
        ᛷᛸᛱ r0 = r7.ᲁᛳᛵᲀ;
        ᛷᛸᛱ r1 = this.ᛶᛴᛵᲁ;
        boolean z2 = true;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r0, r1)) {
            z = false;
        } else {
            r7.ᲁᛳᛵᲀ = r1;
            z = true;
        }
        if (r7.ᛶᛵ != 2) {
            r7.ᛶᛵ = 2;
            z = true;
        }
        r7.ᛴᛸᲁᛷ = this.ᲈᛵᲇᛶ;
        r7.ᛳᲁᲇ = this.ᲇᛲᛲᛳ;
        r7.ᲈᛴᛱᲇ = ᛸᛲᛵᲁ;
        if (!r7.ᛶᛱᛳᛸ) {
            r7.ᛶᛱᛳᛸ = true;
            z = true;
        }
        if (r7.ᛸᛴᲈᛳ != 2) {
            r7.ᛸᛴᲈᛳ = 2;
        } else {
            z2 = z;
        }
        if (z2) {
            boolean z3 = r7.ᲇᲀᛴᛸ;
            ᛱᛷᛳᛷ r2 = ᛱᛷᛳᛷ.ᛶᛴᛵᲁ;
            if (z3) {
                r7.ᲇᲀᛵᛴ();
                if (r7.ᲁᛵᛵᛶ) {
                    r7.ᲈᛷᛵᛱ().ᛸᛳᛶᲁ(r2);
                }
                r7.ᲁᛱᲀᲈ = null;
            }
            ᲁᛶᛲᛴ r5 = r7.ᛶᛲᲈᲈ;
            if (r5 != null) {
                r5.ᛶᛴᛵᲁ();
                ᲁᲁᲀᛶ r8 = r5.ᛶᛴᛵᲁ;
                if (r8.ᲁᛵᛵᛶ) {
                    r8.ᲈᛸᲇᛴ(r2);
                }
                r5.ᛲᛲᛸᲈ = null;
                ᛳᲇᲈᛲ r9 = r5.ᛷᲈᛸᲀ;
                r9.ᲈᛵᲇᛶ = 0;
                ((ᛳᛶᲀ) r9.ᲇᛲᛲᛳ).ᲈᛵᲇᛶ = 0;
            }
        }
    }
}
