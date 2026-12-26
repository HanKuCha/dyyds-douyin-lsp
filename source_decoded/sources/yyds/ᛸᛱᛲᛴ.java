package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛱᛲᛴ implements ᛴᛵᛲᛶ {
    public final int ᛲᛲᛸᲈ;
    public final ᛷᛵᛱᲀ ᛴᛱᛲᛵ;
    public final int ᛶᛴᛵᲁ;
    public final ᲀᛴᛱᲈ ᛸᛲᛵᲁ;
    public final ᲁᛴᲀᛲ ᛸᛳᛱᛷ;
    public final int ᲁᲈᲁᛶ;
    public final long ᲇᛲᛲᛳ;
    public final ᛱᛴᛲᛷ ᲇᛸᛵᛶ;
    public final int ᲈᛵᲇᛶ;

    public ᛸᛱᛲᛴ(int i, int i2, long j, ᲀᛴᛱᲈ r5, ᛱᛴᛲᛷ r6, ᛷᛵᛱᲀ r7, int i3, int i4, ᲁᛴᲀᛲ r10) {
        this.ᛶᛴᛵᲁ = i;
        this.ᲈᛵᲇᛶ = i2;
        this.ᲇᛲᛲᛳ = j;
        this.ᛸᛲᛵᲁ = r5;
        this.ᲇᛸᛵᛶ = r6;
        this.ᛴᛱᛲᛵ = r7;
        this.ᛲᛲᛸᲈ = i3;
        this.ᲁᲈᲁᛶ = i4;
        this.ᛸᛳᛱᛷ = r10;
        ᛲᛴᲈᛶ[] r0 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
        if (ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(j, ᛲᛲᛳᛸ.ᲇᛲᛲᛳ)) {
            return;
        }
        if (ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j) >= 0.0f) {
            return;
        }
        ᛲᛶᲈᛳ.ᲈᛵᲇᛶ("lineHeight can't be negative (" + ᛲᛲᛳᛸ.ᲇᛲᛲᛳ(j) + ')');
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ᛸᛱᛲᛴ)) {
            return false;
        }
        ᛸᛱᛲᛴ r5 = (ᛸᛱᛲᛴ) obj;
        return this.ᛶᛴᛵᲁ == r5.ᛶᛴᛵᲁ && this.ᲈᛵᲇᛶ == r5.ᲈᛵᲇᛶ && ᛲᛲᛳᛸ.ᛶᛴᛵᲁ(this.ᲇᛲᛲᛳ, r5.ᲇᛲᛲᛳ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛲᛵᲁ, r5.ᛸᛲᛵᲁ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᲇᛸᛵᛶ, r5.ᲇᛸᛵᛶ) && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛴᛱᛲᛵ, r5.ᛴᛱᛲᛵ) && this.ᛲᛲᛸᲈ == r5.ᛲᛲᛸᲈ && this.ᲁᲈᲁᛶ == r5.ᲁᲈᲁᛶ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(this.ᛸᛳᛱᛷ, r5.ᛸᛳᛱᛷ);
    }

    public final int hashCode() {
        int i = ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲈᛵᲇᛶ, Integer.hashCode(this.ᛶᛴᛵᲁ) * 31, 31);
        ᛲᛴᲈᛶ[] r2 = ᛲᛲᛳᛸ.ᲈᛵᲇᛶ;
        int i2 = ᲁᛴᛸᛱ.ᛸᛳᛱᛷ(i, 31, this.ᲇᛲᛲᛳ);
        ᲀᛴᛱᲈ r3 = this.ᛸᛲᛵᲁ;
        int iHashCode = (i2 + (r3 != null ? r3.hashCode() : 0)) * 31;
        ᛱᛴᛲᛷ r4 = this.ᲇᛸᛵᛶ;
        int iHashCode2 = (iHashCode + (r4 != null ? r4.hashCode() : 0)) * 31;
        ᛷᛵᛱᲀ r5 = this.ᛴᛱᛲᛵ;
        int i3 = ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᲁᲈᲁᛶ, ᲁᛴᛸᛱ.ᲁᲈᲁᛶ(this.ᛲᛲᛸᲈ, (iHashCode2 + (r5 != null ? r5.hashCode() : 0)) * 31, 31), 31);
        ᲁᛴᲀᛲ r6 = this.ᛸᛳᛱᛷ;
        return i3 + (r6 != null ? r6.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) ᛳᛱᛸᛷ.ᛶᛴᛵᲁ(this.ᛶᛴᛵᲁ)) + ", textDirection=" + ((Object) ᛴᛸᛸᛷ.ᛶᛴᛵᲁ(this.ᲈᛵᲇᛶ)) + ", lineHeight=" + ((Object) ᛲᛲᛳᛸ.ᛸᛲᛵᲁ(this.ᲇᛲᛲᛳ)) + ", textIndent=" + this.ᛸᛲᛵᲁ + ", platformStyle=" + this.ᲇᛸᛵᛶ + ", lineHeightStyle=" + this.ᛴᛱᛲᛵ + ", lineBreak=" + ((Object) ᲀᲀᛸᛶ.ᛶᛴᛵᲁ(this.ᛲᛲᛸᲈ)) + ", hyphens=" + ((Object) ᛸᛶᛴᛳ.ᛶᛴᛵᲁ(this.ᲁᲈᲁᛶ)) + ", textMotion=" + this.ᛸᛳᛱᛷ + ')';
    }

    public final ᛸᛱᛲᛴ ᛶᛴᛵᲁ(ᛸᛱᛲᛴ r12) {
        return r12 == null ? this : ᛷᛱᲁᛱ.ᛶᛴᛵᲁ(this, r12.ᛶᛴᛵᲁ, r12.ᲈᛵᲇᛶ, r12.ᲇᛲᛲᛳ, r12.ᛸᛲᛵᲁ, r12.ᲇᛸᛵᛶ, r12.ᛴᛱᛲᛵ, r12.ᛲᛲᛸᲈ, r12.ᲁᲈᲁᛶ, r12.ᛸᛳᛱᛷ);
    }
}
