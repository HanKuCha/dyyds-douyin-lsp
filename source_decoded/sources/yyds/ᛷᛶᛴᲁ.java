package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛶᛴᲁ implements AutoCloseable {
    public final String ᛲᛲᛸᲈ;
    public final ᛸᛴᲀᲈ ᛴᛱᛲᛵ;
    public final ᛷᲀᛲᛶ ᛸᛳᛱᛷ = new ᛷᲀᛲᛶ(new ᛷᲀᛴᛱ(this, 18));
    public final ᛶᲀᲇᲁ ᲁᲈᲁᛶ;

    public ᛷᛶᛴᲁ(ᛸᛴᲀᲈ r1, String str, ᛶᲀᲇᲁ r3) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = str;
        this.ᲁᲈᲁᛶ = r3;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        ᛷᲀᛲᛶ r2 = this.ᛸᛳᛱᛷ;
        if (r2.ᛲᛲᛸᲈ != ᛱᲇᛵ.ᲇᲈᛱᛵ) {
            ((ᛶᲇᛳᲈ) r2.getValue()).close();
        }
    }
}
