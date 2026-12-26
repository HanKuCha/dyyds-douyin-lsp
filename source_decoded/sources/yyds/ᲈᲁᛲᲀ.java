package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final /* synthetic */ class ᲈᲁᛲᲀ implements Runnable {
    public final /* synthetic */ ᛶᛱᛴᛶ ᛲᛲᛸᲈ;
    public final /* synthetic */ byte ᛴᛱᛲᛵ;
    public final /* synthetic */ String ᲁᲈᲁᛶ;

    public /* synthetic */ ᲈᲁᛲᲀ(ᛶᛱᛴᛶ r1, String str, byte b) {
        this.ᛴᛱᛲᛵ = b;
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.ᛴᛱᛲᛵ;
        String str = this.ᲁᲈᲁᛶ;
        ᛶᛱᛴᛶ r2 = this.ᛲᛲᛸᲈ;
        switch (b) {
            case ᲀᛱᲇ.ᛴᛱᛲᛵ /* 0 */:
                r2.ᛶᛴᛵᲁ();
                r2.ᲇᛲᛲᛳ = ᛵᲀᛲᲀ.ᲀᛱᛶ(str);
                break;
            default:
                ᛵᲀᛲᲀ r3 = r2.ᲇᛲᛲᛳ;
                if (r3 != null) {
                    r3.ᛶᲈᛸ = str;
                    r3.ᛸᛲᲁᲀ();
                }
                break;
        }
    }
}
