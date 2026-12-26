package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛴᛲ extends ᛵᲁᛴᛳ implements ᛶᲀᲇᲁ {
    public final /* synthetic */ byte ᛲᛲᛸᲈ;
    public final /* synthetic */ ᲁᲀᛸᛱ ᲁᲈᲁᛶ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ᲁᛴᛲ(ᲁᲀᛸᛱ r1, byte b) {
        super(2);
        this.ᛲᛲᛸᲈ = b;
        this.ᲁᲈᲁᛶ = r1;
    }

    @Override // yyds.ᛶᲀᲇᲁ
    public final Object ᛴᛱᛲᛵ(Object obj, Object obj2) {
        byte b = this.ᛲᛲᛸᲈ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᲁᲀᛸᛱ r2 = this.ᲁᲈᲁᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r2.ᛶᛴᛵᲁ().ᛲᛲᛸᲈ = (ᛸᲈᛸᲀ) obj2;
                break;
            case 1:
                ᲀᛷᲈᲁ r3 = (ᲀᛷᲈᲁ) obj;
                ᛴᲀᛸᛸ r0 = new ᛴᲀᛸᛸ(r2.ᛶᛴᛵᲁ(), (ᛶᲀᲇᲁ) obj2);
                if (!ᛸᲁᛴᛵ.ᛶᛴᛵᲁ(r3.ᛲᲀᛳᛶ, r0)) {
                    r3.ᛲᲀᛳᛶ = r0;
                    r3.ᲁᛵᛵᛶ();
                }
                break;
            default:
                ᲀᛷᲈᲁ r4 = (ᲀᛷᲈᲁ) obj;
                ᛷᲈᲁᛱ r5 = r4.ᲁᛱᲀᲈ;
                if (r5 == null) {
                    r5 = new ᛷᲈᲁᛱ(r4);
                    r4.ᲁᛱᲀᲈ = r5;
                }
                r2.ᛶᛴᛵᲁ = r5;
                r2.ᛶᛴᛵᲁ().ᲇᛸᛵᛶ();
                r2.ᛶᛴᛵᲁ();
                break;
        }
        return r1;
    }
}
