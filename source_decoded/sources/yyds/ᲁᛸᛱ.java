package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛸᛱ implements Runnable {
    public final /* synthetic */ ᲇᛵᛸᲀ ᛲᛲᛸᲈ;
    public final /* synthetic */ boolean ᛴᛱᛲᛵ;

    public ᲁᛸᛱ(ᲇᛵᛸᲀ r1, boolean z) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᛴᛱᛲᛵ = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᲀᛵᛴᛶ.ᛴᛱᛲᛵ();
        ᲀᲇᲈ r0 = this.ᛲᛲᛸᲈ.ᛶᛴᛵᲁ;
        boolean z = r0.ᛶᛴᛵᲁ;
        boolean z2 = this.ᛴᛱᛲᛵ;
        r0.ᛶᛴᛵᲁ = z2;
        if (z != z2) {
            ((ᲀᲈᲈ) r0.ᲈᛵᲇᛶ).ᛶᛴᛵᲁ(z2);
        }
    }
}
