package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛸᛱ extends ᛳᲁᲈᛶ {
    public final /* synthetic */ ᛲᛲᲀᛳ ᛲᛴᲁᛷ;
    public final /* synthetic */ ᛱᛵᲈᛵ ᲇᲈᛱᛵ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ᛶᛲᛸᛱ(ᛱᛵᲈᛵ r1, ᛱᛵᲈᛵ r2, ᛲᛲᲀᛳ r3) {
        super(r2);
        this.ᲇᲈᛱᛵ = r1;
        this.ᛲᛴᲁᛷ = r3;
    }

    @Override // yyds.ᛳᲁᲈᛶ
    public final boolean ᲇᛲᛲᛳ() {
        ᛱᛵᲈᛵ r2 = this.ᲇᲈᛱᛵ;
        if (r2.getInternalPopup().ᛶᛴᛵᲁ()) {
            return true;
        }
        r2.ᛷᲈᛸᲀ.ᲀᛵᛵᲁ(ᛷᛳᛵᛳ.ᲈᛵᲇᛶ(r2), ᛷᛳᛵᛳ.ᛶᛴᛵᲁ(r2));
        return true;
    }

    @Override // yyds.ᛳᲁᲈᛶ
    public final ᛱᲇᲈ ᲈᛵᲇᛶ() {
        return this.ᛲᛴᲁᛷ;
    }
}
