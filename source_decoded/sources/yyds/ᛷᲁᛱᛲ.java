package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
final class ᛷᲁᛱᛲ extends ᛳᛳᲀᛵ {
    public final ᛶᛵᲁᛵ ᛶᛴᛵᲁ;
    public final ᛷᛲᲁᛶ ᛸᛲᛵᲁ;
    public final boolean ᲇᛲᛲᛳ;
    public final ᲁᛸᲁᛸ ᲈᛵᲇᛶ;

    public ᛷᲁᛱᛲ(ᛶᛵᲁᛵ r1, ᲁᛸᲁᛸ r2, boolean z, ᛷᛲᲁᛶ r4) {
        this.ᛶᛴᛵᲁ = r1;
        this.ᲈᛵᲇᛶ = r2;
        this.ᲇᛲᛲᛳ = z;
        this.ᛸᛲᛵᲁ = r4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ᛷᲁᛱᛲ.class != obj.getClass()) {
            return false;
        }
        ᛷᲁᛱᛲ r3 = (ᛷᲁᛱᛲ) obj;
        return ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ, r3.ᛶᛴᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ, r3.ᲈᛵᲇᛶ) && this.ᲇᛲᛲᛳ == r3.ᲇᛲᛲᛳ && this.ᛸᛲᛵᲁ == r3.ᛸᛲᛵᲁ;
    }

    public final int hashCode() {
        ᛶᛵᲁᛵ r1 = this.ᛶᛴᛵᲁ;
        int iHashCode = (r1 != null ? r1.hashCode() : 0) * 31;
        ᲁᛸᲁᛸ r2 = this.ᲈᛵᲇᛶ;
        return this.ᛸᛲᛵᲁ.hashCode() + ᲁᛲᲀᛸ.ᲇᛲᛲᛳ((((iHashCode + (r2 != null ? r2.hashCode() : 0)) * 31) + 1237) * 31, 29791, this.ᲇᛲᛲᛳ);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final ᲁᛱᛵᲁ ᛸᛲᛵᲁ() {
        return new ᛳᛲᛸᲁ(this.ᛶᛴᛵᲁ, this.ᲈᛵᲇᛶ, this.ᲇᛲᛲᛳ, this.ᛸᛲᛵᲁ);
    }

    @Override // yyds.ᛳᛳᲀᛵ
    public final void ᲇᛸᛵᛶ(ᲁᛱᛵᲁ r7) {
        boolean z;
        boolean z2;
        ᛳᛲᛸᲁ r8 = (ᛳᛲᛸᲁ) r7;
        ᛱᛵᲈᛸ r0 = r8.ᛳᲈᲁᛲ;
        ᛶᛵᲁᛵ r1 = r8.ᛶᲈᛸ;
        ᛶᛵᲁᛵ r2 = this.ᛶᛴᛵᲁ;
        boolean z3 = true;
        if (ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r1, r2)) {
            z = false;
        } else {
            r8.ᛷᛵᲈᛱ();
            r8.ᛶᲈᛸ = r2;
            r8.ᛸᛴᲈᛳ = r2;
            z = true;
        }
        ᲁᛸᲁᛸ r3 = r8.ᲈᛴᛱᲇ;
        ᲁᛸᲁᛸ r5 = this.ᲈᛵᲇᛶ;
        if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3, r5)) {
            r8.ᲈᛴᛱᲇ = r5;
            z = true;
        }
        boolean z4 = r8.ᛶᛱᛳᛸ;
        boolean z5 = this.ᲇᛲᛲᛳ;
        if (z4 != z5) {
            if (z5) {
                r8.ᛸᛸᛶᲈ(r0);
            } else {
                r8.ᛲᛸᛱᛷ(r0);
                r8.ᛷᛵᲈᛱ();
            }
            ᛳᛱᛶᛸ.ᛵᛷᛶ(r8);
            r8.ᛶᛱᛳᛸ = z5;
        }
        r8.ᲇᲈᛷᲈ = this.ᛸᛲᛵᲁ;
        boolean z6 = r8.ᛵᛸᛵᛴ;
        ᛶᛵᲁᛵ r4 = r8.ᛶᲈᛸ;
        if (z6 == (r4 == null)) {
            z2 = z6;
            z3 = z;
        } else {
            z2 = r4 == null;
            r8.ᛵᛸᛵᛴ = z2;
            if (z2 || r8.ᲁᛵᛵᛶ != null) {
                z6 = z2;
                z2 = z6;
                z3 = z;
            }
        }
        if (z3) {
            ᛳᲈᲀᛳ r6 = r8.ᲁᛵᛵᛶ;
            if (r6 != null) {
                r8.ᛲᛸᛱᛷ(r6);
            } else if (!z2) {
            }
            r8.ᲁᛵᛵᛶ = null;
            r8.ᲈᛸᲇᛴ();
        }
        r0.ᛷᛵᲈᛱ(r8.ᛸᛴᲈᛳ);
    }
}
