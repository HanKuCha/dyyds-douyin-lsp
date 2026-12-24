package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ᲁᛵᲀᛵ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᲈᲇᛱᲁ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᲀᛳᛲ ᲁᲈᲁᛶ;

    public /* synthetic */ ᲁᛵᲀᛵ(ᲈᲇᛱᲁ r1, ᛶᲀᛳᛲ r2, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = r2;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛸᛳᛱᛷ r2 = null;
        ᛶᲀᛳᛲ r3 = this.ᲁᲈᲁᛶ;
        ᲈᲇᛱᲁ r5 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                Object obj = r3.ᛴᛱᛲᛵ;
                if (obj == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374976959483904L);
                } else {
                    r2 = (ᛸᛳᛱᛷ) obj;
                }
                ᲈᲀᛳᛷ.ᛸᛴᲈᛳ(r5, r2);
                break;
            default:
                Object obj2 = r3.ᛴᛱᛲᛵ;
                if (obj2 == null) {
                    ᲁᛱᛶᛷ.ᛸᛳᛶᲁ(-374762211119104L);
                } else {
                    r2 = (ᛸᛳᛱᛷ) obj2;
                }
                ᲈᲀᛳᛷ.ᛸᛴᲈᛳ(r5, r2);
                break;
        }
        return r1;
    }
}
