package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᛱᛷᛷ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᲀᛳᛶᲁ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲈᛱᛷᛷ(ᲀᛳᛶᲁ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᲀᛳᛶᲁ r4 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Boolean.valueOf((ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r4.ᛸᛲᛵᲁ.getValue(), r4.ᲇᛲᛲᛳ()) && r4.ᛲᛲᛸᲈ.ᛲᛲᛸᲈ() == Long.MIN_VALUE && !((Boolean) r4.ᲁᲈᲁᛶ.getValue()).booleanValue()) ? false : true);
            default:
                return Long.valueOf(r4.ᲈᛵᲇᛶ());
        }
    }
}
