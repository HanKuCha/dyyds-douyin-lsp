package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛳᲁᛳ implements Runnable {
    public final /* synthetic */ ᛱᛷᲇᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᲁᛳᲁᛳ(ᛱᛷᲇᛸ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛱᛷᲇᛸ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛳᛳᛸᛳ r2 = r1.dialogImpl;
                if (r2 != null) {
                    r2.ᲇᛲᛲᛳ();
                }
                break;
            default:
                ᛳᛳᛸᛳ r3 = r1.dialogImpl;
                if (r3 != null) {
                    r3.ᛶᛴᛵᲁ(null);
                }
                break;
        }
    }
}
