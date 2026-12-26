package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲈᛸᛲ extends ᛵᲁᛴᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲁᛴᲇᲈ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲇᲈᛸᛲ(ᲁᛴᲇᲈ r1, byte b) {
        super(1);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛲᛲᛸᲈ;
        ᲁᛴᲇᲈ r8 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return Double.valueOf(r8.ᛶᛲᲁᲀ.ᛶᛴᛵᲁ(ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(((Number) obj).doubleValue(), r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ)));
            default:
                return Double.valueOf(ᛲᛸᛸᛲ.ᲈᛵᲇᛶ(r8.ᛷᲈᛸᲀ.ᛶᛴᛵᲁ(((Number) obj).doubleValue()), r8.ᲇᛸᛵᛶ, r8.ᛴᛱᛲᛵ));
        }
    }
}
