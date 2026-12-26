package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛴᲀᛴ implements Runnable {
    public final /* synthetic */ ᛳᲁᛶᛳ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;

    public /* synthetic */ ᛷᛴᲀᛴ(ᛳᲁᛶᛳ r1, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        ᛳᲁᛶᛳ r1 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                ᛱᛴᲀᲁ.ᛶᲈᛸ(new ᛱᛸᲇᛴ(r1, r1.ᛸᛳᛱᛷ.ᛶᛲᲈᲈ));
                break;
            default:
                ᛵᲀᛲᲀ r0 = r1.ᛸᛳᛱᛷ;
                ᛳᛱᛶᛸ r2 = r0.ᲇᛵᲀᛷ;
                if (r2 == null) {
                    r2 = new ᛳᛱᛶᛸ(r1, (byte) 2);
                    r0.ᲇᛵᲀᛷ = r2;
                }
                r2.ᲀᛵᛵᲁ(r0);
                ᛱᛴᲀᲁ.ᛵᛸᛵᛴ(r1.ᲈᛵᲇᛶ(null), new ᛵᲁᲈᲁ(this, (byte) 21));
                break;
        }
    }
}
