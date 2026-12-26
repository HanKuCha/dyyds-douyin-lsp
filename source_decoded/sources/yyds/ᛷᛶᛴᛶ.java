package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛷᛶᛴᛶ implements ᛷᛲᲁᛶ {
    public final /* synthetic */ ᛶᛴᛶᛵ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛷᛶᛴᛶ(ᛶᛴᛶᛵ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // yyds.ᛷᛲᲁᛶ
    public final Object ᲈᛵᲇᛶ() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛲᛱᛴᲀ r1 = ᛲᛱᛴᲀ.ᛶᛴᛵᲁ;
        ᛶᛴᛶᛵ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛷᛲᲁᛶ r3 = (ᛷᛲᲁᛶ) r2.getValue();
                if (r3 != null) {
                    r3.ᲈᛵᲇᛶ();
                }
                return Boolean.TRUE;
            case 1:
                ᛷᛲᲁᛶ r4 = (ᛷᛲᲁᛶ) r2.getValue();
                if (r4 != null) {
                    r4.ᲈᛵᲇᛶ();
                }
                return r1;
            case 2:
                r2.setValue(Boolean.FALSE);
                return r1;
            case 3:
                r2.setValue(Boolean.FALSE);
                return r1;
            default:
                r2.setValue(Boolean.FALSE);
                return r1;
        }
    }
}
