package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛸᛲᲈᲁ extends ᛷᲇᛲᛷ implements ᛴᲈᲁᲈ {
    public final /* synthetic */ ᛸᛸᲁᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛲᛶᛴᲀ ᲁᲈᲁᛶ;

    /* JADX WARN: Illegal instructions before constructor call */
    public ᛸᛲᲈᲁ(ᛸᛸᲁᛸ r2, ᛲᛶᛴᲀ r3) {
        ᛶᲀᲇᛶ r0 = ᛶᲀᲇᛶ.ᲈᛴᛱᲇ;
        this.ᛲᛲᛸᲈ = r2;
        this.ᲁᲈᲁᛶ = r3;
        super(r0);
    }

    @Override // yyds.ᛴᲈᲁᲈ
    public final void ᲀᛵᛵᲁ(Throwable th, ᲁᲇᛷᛱ r5) throws Throwable {
        ᛸᛸᲁᛸ r2 = this.ᛲᛲᛸᲈ;
        ᛲᛶᛴᲀ r3 = this.ᲁᲈᲁᛶ;
        ᛳᛱᛶᛸ.ᛸᛴᲈᛳ(th, new ᲀᛶᛱᲀ(r2, r3, (byte) 2));
        ᛴᲈᲁᲈ r4 = (ᛴᲈᲁᲈ) r3.ᛴᛱᛲᛵ.ᛳᲈᲁᛲ(ᛶᲀᲇᛶ.ᲈᛴᛱᲇ);
        if (r4 == null) {
            throw th;
        }
        r4.ᲀᛵᛵᲁ(th, r5);
    }
}
