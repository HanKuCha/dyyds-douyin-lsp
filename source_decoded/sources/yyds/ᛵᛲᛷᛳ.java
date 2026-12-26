package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛲᛷᛳ implements Runnable {
    public final /* synthetic */ ᛳᲇᲇᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛵᛲᛷᛳ(ᛳᲇᲇᛶ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛳᲇᲇᛶ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᲇᲇᛶᲀ r2 = r1.dialogImpl;
                if (r2 != null) {
                    r2.ᲇᛲᛲᛳ();
                }
                break;
            default:
                ᲇᲇᛶᲀ r3 = r1.dialogImpl;
                if (r3 != null) {
                    r3.ᛶᛴᛵᲁ(r3.bkg);
                }
                break;
        }
    }
}
