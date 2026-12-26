package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲈᲈᲀ extends ᛵᛵᛶᲀ {
    public final /* synthetic */ byte ᲈᛵᲇᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲈᲈᲀ(ᛷᛲᲁᛶ r1, byte b) {
        super(r1);
        this.ᲈᛵᲇᛶ = b;
    }

    @Override // yyds.ᛵᛵᛶᲀ
    public final ᛱᛶᛷᛳ ᛶᛴᛵᲁ(Object obj) {
        switch (this.ᲈᛵᲇᛶ) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                return new ᛱᛶᛷᛳ(this, obj, obj == null, ᛴᛶᛲᲀ.ᛸᛳᛶᲁ, true);
            default:
                return new ᛱᛶᛷᛳ(this, obj, obj == null, null, false);
        }
    }
}
