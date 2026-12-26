package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᲀᛶᲈ implements ᛱᲁᲇᲇ {
    public final ᛶᛴᛲᲀ ᛲᛲᛸᲈ;
    public final short ᛴᛱᛲᛵ;

    /* JADX WARN: Multi-variable type inference failed */
    public ᛴᲀᛶᲈ(int i, ᛲᛸᛸᛸ r4) {
        this.ᛴᛱᛲᛵ = i;
        this.ᛲᛲᛸᲈ = new ᛶᛴᛲᲀ(new ᲁᛳᛷᲀ(i, r4));
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᲀᛵᛵᲁ(long j, ᛴᛸᲁᛴ r3, ᛴᛸᲁᛴ r4, ᛴᛸᲁᛴ r5) {
        return this.ᛲᛲᛸᲈ.ᲀᛵᛵᲁ(j, r3, r4, r5);
    }

    @Override // yyds.ᲁᲈᛱ
    public final long ᲁᲈᲁᛶ(ᛴᛸᲁᛴ r1, ᛴᛸᲁᛴ r2, ᛴᛸᲁᛴ r3) {
        return ((long) this.ᛴᛱᛲᛵ) * 1000000;
    }

    @Override // yyds.ᲁᲈᛱ
    public final ᛴᛸᲁᛴ ᲇᲈᛷᲈ(long j, ᛴᛸᲁᛴ r3, ᛴᛸᲁᛴ r4, ᛴᛸᲁᛴ r5) {
        return this.ᛲᛲᛸᲈ.ᲇᲈᛷᲈ(j, r3, r4, r5);
    }
}
