package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛲᲀᲇᛱ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᛶᲈᛸᛲ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛲᲀᲇᛱ(ᛶᲈᛸᛲ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛶᲈᛸᛲ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return (ᛴᛸᲈᛳ) r2.ᛶᛴᛵᲁ.getValue();
            default:
                r2.ᲇᛲᛲᛳ.setValue(ᲈᛴᲀᛲ.ᛶᛴᛵᲁ);
                ᛳᛷᲀᛴ r0 = r2.ᲈᛵᲇᛶ;
                ᛶᛳᛲᲇ r1 = ᛶᛳᛲᲇ.ᛴᛱᛲᛵ;
                r0.setValue(r1);
                r2.ᛸᛲᛵᲁ.setValue(r1);
                return ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        }
    }
}
