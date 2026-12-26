package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛷᛸᛸ implements ᛳᛸᲈᛴ {
    public final long ᛲᛲᛸᲈ;
    public final ᛷᲈᛶᲀ ᛴᛱᛲᛵ;
    public final ᛶᛴᛲᛵ ᛸᛳᛱᛷ;
    public final Object ᲁᲈᲁᛶ;

    public ᛸᛷᛸᛸ(ᛷᲈᛶᲀ r1, long j, Object obj, ᛶᛴᛲᛵ r5) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = j;
        this.ᲁᲈᲁᛶ = obj;
        this.ᛸᛳᛱᛷ = r5;
    }

    @Override // yyds.ᛳᛸᲈᛴ
    public final void ᛶᛴᛵᲁ() {
        ᛷᲈᛶᲀ r0 = this.ᛴᛱᛲᛵ;
        synchronized (r0) {
            if (this.ᛲᛲᛸᲈ < r0.ᛵᛷᛶ()) {
                return;
            }
            Object[] objArr = r0.ᛶᛲᲁᲀ;
            if (ᲀᛵᛴᛶ.ᲇᲈᛱᛵ(objArr, this.ᛲᛲᛸᲈ) != this) {
                return;
            }
            ᲀᛵᛴᛶ.ᲇᛵᲀᛷ(objArr, this.ᛲᛲᛸᲈ, ᲀᛵᛴᛶ.ᛴᛱᛲᛵ);
            r0.ᛷᲈᛸᲀ();
        }
    }
}
