package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᛸᲇᲇ extends ᛱᛴᛴᲁ {
    public final /* synthetic */ byte ᛶᛴᛵᲁ;
    public final /* synthetic */ ᛱᛴᲀᲁ ᲈᛵᲇᛶ;

    public /* synthetic */ ᲇᛸᲇᲇ(ᛱᛴᲀᲁ r1, byte b) {
        this.ᛶᛴᛵᲁ = b;
        this.ᲈᛵᲇᛶ = r1;
    }

    @Override // yyds.ᛱᛴᛴᲁ
    public final void ᛶᛴᛵᲁ() {
        byte b = this.ᛶᛴᛵᲁ;
        ᛱᛴᲀᲁ r2 = this.ᲈᛵᲇᛶ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛴᲈᲁᛷ r3 = (ᛴᲈᲁᛷ) r2;
                r3.ᛲᛸᛱᛷ = r3.dialogImpl.ᲇᛲᛲᛳ.getY();
                ᛱᛴᲀᲁ.ᲇᲀᛴᛸ("#TouchDown: " + r3.ᛲᛸᛱᛷ);
                break;
            default:
                ᛱᲈᲈ r4 = (ᛱᲈᲈ) r2;
                r4.ᛶᛵᛵᛷ = r4.dialogImpl.bkg.getY();
                break;
        }
    }
}
