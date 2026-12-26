package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᛱᲈᛲ implements Runnable {
    public final /* synthetic */ ᛷᛲᛱ ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛱᛴᲀᲀ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛶᲀᛸᛱ ᛸᛳᛱᛷ;
    public final /* synthetic */ ᛳᛱᛶᲈ ᲁᲈᲁᛶ;

    public ᛲᛱᲈᛲ(ᛶᲀᛸᛱ r1, ᛱᛴᲀᲀ r2, ᛷᛲᛱ r3, ᛳᛱᛶᲈ r4) {
        this.ᛸᛳᛱᛷ = r1;
        this.ᛴᛱᛲᛵ = r2;
        this.ᛲᛲᛸᲈ = r3;
        this.ᲁᲈᲁᛶ = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᛲᛴᲇᛶ r0 = (ᛲᛴᲇᛶ) this.ᛸᛳᛱᛷ.ᛲᛲᛸᲈ;
        ᛱᛴᲀᲀ r1 = this.ᛴᛱᛲᛵ;
        if (r1 != null) {
            r0.ᲇᛵᲀᛷ = true;
            r1.ᲈᛵᲇᛶ.ᲇᛲᛲᛳ(false);
            r0.ᲇᛵᲀᛷ = false;
        }
        ᛷᛲᛱ r2 = this.ᛲᛲᛸᲈ;
        if (r2.isEnabled() && r2.hasSubMenu()) {
            this.ᲁᲈᲁᛶ.ᛵᛷᛶ(r2, null, 4);
        }
    }
}
