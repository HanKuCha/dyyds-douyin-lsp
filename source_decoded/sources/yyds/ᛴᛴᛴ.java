package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛴᛴ implements ᲇᛶᛸᛴ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ Object ᲈᛵᲇᛶ;

    public /* synthetic */ ᛴᛴᛴ(Object obj, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = obj;
    }

    @Override // yyds.ᲇᛶᛸᛴ
    public final void ᛶᛴᛵᲁ() {
        byte b = this.ᛶᛴᛵᲁ;
        Object obj = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᲈᛶᛱ r1 = (ᛳᲈᛶᛱ) obj;
                r1.dismiss();
                r1.ᲁᲈᛳᛸ.ᛴᛱᛲᛵ();
                break;
            case 1:
                ((ᛶᛴᛱᛴ) obj).ᲈᛵᲇᛶ.ᲈᛵᲇᛶ();
                break;
            case 2:
                ᛶᛴᛶᛵ r2 = ((ᛱᛷᛴᛷ) obj).ᛶᛴᛵᲁ;
                if (((Boolean) r2.getValue()).booleanValue()) {
                    r2.setValue(Boolean.FALSE);
                }
                break;
            default:
                ((ᲀᛳᛶᲁ) obj).ᛸᛳᛱᛷ();
                break;
        }
    }
}
