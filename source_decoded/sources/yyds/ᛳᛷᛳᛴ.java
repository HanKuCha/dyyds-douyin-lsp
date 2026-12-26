package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛷᛳᛴ implements Runnable {
    public final /* synthetic */ long ᛲᛲᛸᲈ;
    public final /* synthetic */ ᛸᛸᛴᛸ ᛴᛱᛲᛵ;

    public ᛳᛷᛳᛴ(ᛸᛸᛴᛸ r1, long j) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ᛸᛸᛴᛸ r0 = this.ᛴᛱᛲᛵ;
        if (r0.ᛴᛱᛲᛵ) {
            float f = ᛲᛸᛸᛲ.ᲇᛲᛲᛳ((System.currentTimeMillis() - this.ᛲᛲᛸᲈ) / r0.ᛲᛲᛸᲈ, 0.0f, 1.0f);
            float f2 = 1.0f - f;
            r0.ᲇᛸᛵᛶ = 1.0f - ((f2 * f2) * f2);
            r0.invalidateSelf();
            if (f < 1.0f) {
                r0.scheduleSelf(this, 16L);
                return;
            }
            r0.ᛴᛱᛲᛵ = false;
            r0.ᲇᛸᛵᛶ = -1.0f;
            r0.invalidateSelf();
        }
    }
}
