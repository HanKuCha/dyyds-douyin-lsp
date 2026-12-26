package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᛸᛴᛴ extends ᛵᲁᛴᛳ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᛷᲀᛸᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲈᲈᲀᲁ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛸᲈᛱᛸ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛱᛸᛴᛴ(ᛷᲀᛸᛶ r1, ᛸᲈᛱᛸ r2, ᲈᲈᲀᲁ r3) {
        super(0);
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r2;
        this.ᛸᛳᛱᛷ = r3;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        ᛸᲈᛱᛸ r0 = this.ᲁᲈᲁᛶ;
        ᛷᲀᛸᛶ r1 = this.ᛲᛲᛸᲈ;
        r1.removeOnAttachStateChangeListener(r0);
        ᛵᛳᲁᲈ.ᛶᛲᲁᲀ(r1).ᛶᛴᛵᲁ.remove(this.ᛸᛳᛱᛷ);
        return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
    }
}
