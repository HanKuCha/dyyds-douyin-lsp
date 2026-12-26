package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛴᛸᛲ extends ᲈᛸᲇᛴ {
    public long ᛶᛴᛵᲁ;
    public ᛶᛴᛲᛵ ᲈᛵᲇᛶ;

    @Override // yyds.ᲈᛸᲇᛴ
    public final boolean ᛶᛴᛵᲁ(ᲈᲇᛱᲀ r5) {
        ᛷᲈᛶᲀ r6 = (ᛷᲈᛶᲀ) r5;
        if (this.ᛶᛴᛵᲁ >= 0) {
            return false;
        }
        long j = r6.ᲁᛱᲇᛳ;
        if (j < r6.ᛲᛴᲁᛷ) {
            r6.ᛲᛴᲁᛷ = j;
        }
        this.ᛶᛴᛵᲁ = j;
        return true;
    }

    @Override // yyds.ᲈᛸᲇᛴ
    public final ᛲᛲᛷ[] ᲈᛵᲇᛶ(ᲈᲇᛱᲀ r5) {
        long j = this.ᛶᛴᛵᲁ;
        this.ᛶᛴᛵᲁ = -1L;
        this.ᲈᛵᲇᛶ = null;
        return ((ᛷᲈᛶᲀ) r5).ᛶᛱᛳᛸ(j);
    }
}
