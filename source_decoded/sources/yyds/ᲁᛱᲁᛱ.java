package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᲁᛱ extends ᛵᲁᛴᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛴᛲᛱᛷ[] ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲁᛱᲁᛱ(ᛴᛲᛱᛷ[] r1, byte b) {
        super(2);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛴᛲᛱᛷ[] r1 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Float.valueOf(ᲁᛱᛶᛷ.ᛶᛱᛳᛸ((ᛵᲈᛸᛶ) obj, true, r1, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(ᲁᛱᛶᛷ.ᛶᛱᛳᛸ((ᛵᲈᛸᛶ) obj, false, r1, ((Number) obj2).floatValue()));
        }
    }
}
