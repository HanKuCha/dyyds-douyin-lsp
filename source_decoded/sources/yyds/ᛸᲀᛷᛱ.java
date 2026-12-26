package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᛸᲀᛷᛱ implements Runnable {
    public final /* synthetic */ ᛶᲇᛴᛸ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛸᲀᛷᛱ(ᛶᲇᛴᛸ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛶᲇᛴᛸ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r1.ᛲᛴᲁᛷ();
                break;
            case 1:
                r1.ᲇᲈᛷᲈ = false;
                if (r1.ᛸᛳᛶᲁ) {
                    r1.ᛵᛷᛶ(r1.ᛸᛲᛵᲁ());
                }
                break;
            case 2:
                r1.ᲇᲈᛱᛵ();
                break;
            default:
                r1.ᲀᛵᛵᲁ();
                break;
        }
    }
}
