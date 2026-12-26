package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛴᛵᲁᛵ implements ᛶᲇᲇᛲ {
    public boolean ᛲᛲᛸᲈ;
    public final ᛴᲇᛷᛶ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛲᛸᲈᲁ ᲁᲈᲁᛶ;

    public ᛴᛵᲁᛵ(ᛲᛸᲈᲁ r2) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛴᛱᛲᛵ = new ᛴᲇᛷᛶ(((ᛵᛵᛲᛴ) r2.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ());
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.ᛲᛲᛸᲈ) {
            return;
        }
        this.ᛲᛲᛸᲈ = true;
        ᛲᛸᲈᲁ r0 = this.ᲁᲈᲁᛶ;
        ((ᛵᛵᛲᛴ) r0.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).flush();
        ᛴᲇᛷᛶ r3 = this.ᛴᛱᛲᛵ;
        ᛳᲀᲁᛲ r1 = r3.ᲇᛸᛵᛶ;
        r3.ᲇᛸᛵᛶ = ᛳᲀᲁᛲ.ᛸᛲᛵᲁ;
        r1.ᛶᛴᛵᲁ();
        r1.ᲈᛵᲇᛶ();
        r0.ᛸᛲᛵᲁ = (byte) 3;
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Flushable
    public final void flush() {
        if (this.ᛲᛲᛸᲈ) {
            return;
        }
        ((ᛵᛵᛲᛴ) this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).flush();
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final void ᛶᛲᲁᲀ(long j, ᲀᛷᛴᛴ r10) {
        if (this.ᛲᛲᛸᲈ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
        } else {
            ᛷᲇᛱᛳ.ᛶᛴᛵᲁ(r10.ᛲᛲᛸᲈ, 0L, j);
            ((ᛵᛵᛲᛴ) this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).ᛶᛲᲁᲀ(j, r10);
        }
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ;
    }
}
