package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public abstract class ᛶᛴᛸᲈ implements ᛵᛶᛷᲀ {
    public final ᲁᛳᛸᛷ ᛴᛱᛲᛵ = new ᲁᛳᛸᛷ(0);

    public final void ᛴᛱᛲᛵ(int i) {
        ᲁᛳᛸᛷ r0;
        int i2;
        do {
            r0 = this.ᛴᛱᛲᛵ;
            i2 = r0.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!r0.compareAndSet(i2, i2 | i));
    }

    public final boolean ᲇᛸᛵᛶ(int i) {
        return (this.ᛴᛱᛲᛵ.get() & i) != 0;
    }
}
