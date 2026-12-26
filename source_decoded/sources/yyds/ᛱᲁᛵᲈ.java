package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛱᲁᛵᲈ implements Runnable {
    public final /* synthetic */ ᛱᛸᲇᛴ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛱᲁᛵᲈ(ᛱᛸᲇᛴ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛱᛸᲇᛴ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛶᛷᛵᛴ r0 = new ᛶᛷᛵᛴ((byte) 3);
                ᛳᲁᛶᛳ r2 = r1.ᛲᛲᛸᲈ;
                r0.ᛴᛱᛲᛵ(r2.ᛸᛳᛱᛷ);
                r2.ᲇᛲᛲᛳ();
                long j = r2.ᛸᛳᛱᛷ.ᛵᛸᛵᛴ;
                if (j > 0) {
                    r2.ᛸᛲᛵᲁ.postDelayed(new ᛵᲁᲈᲁ(this, (byte) 22), j);
                }
                break;
            default:
                ᛳᲁᛶᛳ r6 = r1.ᛲᛲᛸᲈ;
                if (r6.ᛸᛳᛱᛷ.ᛷᲀᛴᛱ > -1) {
                    r6.ᛶᛴᛵᲁ(null);
                }
                break;
        }
    }
}
