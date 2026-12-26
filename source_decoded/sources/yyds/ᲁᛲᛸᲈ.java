package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛲᛸᲈ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᛶᛷᛶᲁ ᛲᛲᛸᲈ;
    public final /* synthetic */ long ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛴᛳᲇᛵ ᲀᛵᛵᲁ;
    public final /* synthetic */ long ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᲁᛲᛸᲈ(ᛶᛷᛶᲁ r1, long j, long j2, ᛴᛳᲇᛵ r6) {
        super(0);
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = j;
        this.ᛸᛳᛱᛷ = j2;
        this.ᲀᛵᛵᲁ = r6;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        ᛶᛷᛶᲁ r0 = this.ᛲᛲᛸᲈ;
        r0.ᛸᛷᛶᛳ().ᛴᛱᛲᛵ = false;
        r0.ᛸᛷᛶᛳ().ᛲᛲᛸᲈ = this.ᲁᲈᲁᛶ;
        r0.ᛸᛷᛶᛳ().ᲁᲈᲁᛶ = this.ᛸᛳᛱᛷ;
        ᲀᛸᲁᛱ r4 = this.ᲀᛵᛵᲁ.ᛴᛱᛲᛵ.ᛸᛲᛵᲁ();
        if (r4 != null) {
            r4.ᲁᲈᲁᛶ(r0.ᛸᛷᛶᛳ());
        }
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
