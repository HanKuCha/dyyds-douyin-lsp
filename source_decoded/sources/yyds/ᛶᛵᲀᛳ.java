package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛶᛵᲀᛳ implements ᲀᛸᲁᛱ {
    public final /* synthetic */ ᛶᛴᛶᛵ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛶᛵᲀᛳ(ᛶᛴᛶᛵ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᲀᛸᲁᛱ
    public final Object ᲁᲈᲁᛶ(Object obj) {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛶᛴᛶᛵ r4 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r4.setValue(new ᛸᲇᛵᛶ(((ᲇᲁᛴᛷ) obj).ᲀᲈᛳᲁ()));
                break;
            case 1:
                ᛷᛶᛴᛶ r0 = new ᛷᛶᛴᛶ(r4, (byte) 0);
                ᛳᛲᲇᲇ[] r5 = ᛸᛷᲀᲈ.ᛶᛴᛵᲁ;
                ((ᛳᛷᛴᛱ) obj).ᛶᛴᛵᲁ(ᲈᛸᲇᲈ.ᲈᛵᲇᛶ, new ᛵᲈᛲᛴ("Dismiss", r0));
                break;
            case 2:
                ᛷᛲᲁᛶ r6 = (ᛷᛲᲁᛶ) r4.getValue();
                if (r6 != null) {
                    r6.ᲈᛵᲇᛶ();
                }
                break;
            default:
                Float f = (Float) obj;
                f.getClass();
                ((ᲀᛸᲁᛱ) r4.getValue()).ᲁᲈᲁᛶ(f);
                break;
        }
        return r1;
    }
}
