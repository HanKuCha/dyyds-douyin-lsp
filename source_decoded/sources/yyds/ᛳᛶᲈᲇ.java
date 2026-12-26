package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛳᛶᲈᲇ extends ᲇᛳᛴᛸ {
    public static final ᛳᛶᲈᲇ ᲁᲈᲁᛶ;
    public ᛱᛲᛸᛲ ᛲᛲᛸᲈ;

    static {
        int i = ᛳᛲᲇᲀ.ᲇᛲᛲᛳ;
        int i2 = ᛳᛲᲇᲀ.ᛸᛲᛵᲁ;
        long j = ᛳᛲᲇᲀ.ᲇᛸᛵᛶ;
        String str = ᛳᛲᲇᲀ.ᛶᛴᛵᲁ;
        ᛳᛶᲈᲇ r0 = new ᛳᛶᲈᲇ();
        r0.ᛲᛲᛸᲈ = new ᛱᛲᛸᛲ(j, str, i, i2);
        ᲁᲈᲁᛶ = r0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final String toString() {
        return "Dispatchers.Default";
    }

    @Override // yyds.ᛴᛶᛲᛳ
    public final void ᛱᛸᛷᛸ(ᲁᲇᛷᛱ r1, Runnable runnable) {
        ᛱᛲᛸᛲ.ᛸᛲᛵᲁ(this.ᛲᛲᛸᲈ, runnable, 6);
    }
}
