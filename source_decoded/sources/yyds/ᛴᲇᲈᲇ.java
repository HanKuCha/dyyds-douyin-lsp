package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲇᲈᲇ implements ᲁᲈᛱ {
    public final long ᛲᛲᛸᲈ;
    public final ᲁᲈᛱ ᛴᛱᛲᛵ;

    public ᛴᲇᲈᲇ(ᲁᲈᛱ r1, long j) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ᛴᲇᲈᲇ)) {
            return false;
        }
        ᛴᲇᲈᲇ r7 = (ᛴᲇᲈᲇ) obj;
        return r7.ᛲᛲᛸᲈ == this.ᛲᛲᛸᲈ && ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r7.ᛴᛱᛲᛵ, this.ᛴᛱᛲᛵ);
    }

    public final int hashCode() {
        return Long.hashCode(this.ᛲᛲᛸᲈ) + (this.ᛴᛱᛲᛵ.hashCode() * 31);
    }

    @Override // yyds.ᲁᲈᛱ
    public final boolean ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᲀᛵᛵᲁ(long j, ᛴᛸᲁᛴ r6, ᛴᛸᲁᛴ r7, ᛴᛸᲁᛴ r8) {
        long j2 = this.ᛲᛲᛸᲈ;
        return j < j2 ? r6 : this.ᛴᛱᛲᛵ.ᲀᛵᛵᲁ(j - j2, r6, r7, r8);
    }

    @Override // yyds.ᲁᲈᛱ
    public final long ᲁᲈᲁᛶ(ᛴᛸᲁᛴ r3, ᛴᛸᲁᛴ r4, ᛴᛸᲁᛴ r5) {
        return this.ᛴᛱᛲᛵ.ᲁᲈᲁᛶ(r3, r4, r5) + this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᲇᲈᛷᲈ(long j, ᛴᛸᲁᛴ r6, ᛴᛸᲁᛴ r7, ᛴᛸᲁᛴ r8) {
        long j2 = this.ᛲᛲᛸᲈ;
        return j < j2 ? r8 : this.ᛴᛱᛲᛵ.ᲇᲈᛷᲈ(j - j2, r6, r7, r8);
    }
}
