package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛷᛷ implements ᛶᲇᲇᛲ {
    public boolean ᛲᛲᛸᲈ;
    public final ᛴᲇᛷᛶ ᛴᛱᛲᛵ;
    public final /* synthetic */ ᛲᛸᲈᲁ ᲁᲈᲁᛶ;

    public ᛵᛶᛷᛷ(ᛲᛸᲈᲁ r2) {
        this.ᲁᲈᲁᛶ = r2;
        this.ᛴᛱᛲᛵ = new ᛴᲇᛷᛶ(((ᛵᛵᛲᛴ) r2.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).ᛴᛱᛲᛵ.ᛶᛴᛵᲁ());
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.ᛲᛲᛸᲈ) {
            return;
        }
        this.ᛲᛲᛸᲈ = true;
        ((ᛵᛵᛲᛴ) this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).ᲈᛴᛱᲇ("0\r\n\r\n");
        ((ᛵᛵᛲᛴ) this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).flush();
        ᛴᲇᛷᛶ r0 = this.ᛴᛱᛲᛵ;
        ᛳᲀᲁᛲ r1 = r0.ᲇᛸᛵᛶ;
        r0.ᲇᛸᛵᛶ = ᛳᲀᲁᛲ.ᛸᛲᛵᲁ;
        r1.ᛶᛴᛵᲁ();
        r1.ᲈᛵᲇᛶ();
        this.ᲁᲈᲁᛶ.ᛸᛲᛵᲁ = (byte) 3;
    }

    @Override // yyds.ᛶᲇᲇᛲ, java.io.Flushable
    public final synchronized void flush() {
        if (this.ᛲᛲᛸᲈ) {
            return;
        }
        ((ᛵᛵᛲᛴ) this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ).flush();
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final void ᛶᛲᲁᲀ(long j, ᲀᛷᛴᛴ r7) {
        if (this.ᛲᛲᛸᲈ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return;
        }
        if (j == 0) {
            return;
        }
        ᛵᛵᛲᛴ r4 = (ᛵᛵᛲᛴ) this.ᲁᲈᲁᛶ.ᲇᛲᛲᛳ.ᛸᛳᛱᛷ;
        if (r4.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return;
        }
        r4.ᛲᛲᛸᲈ.ᛵᛸᛵᛴ(j);
        r4.ᲈᛵᲇᛶ();
        r4.ᲈᛴᛱᲇ("\r\n");
        r4.ᛶᛲᲁᲀ(j, r7);
        r4.ᲈᛴᛱᲇ("\r\n");
    }

    @Override // yyds.ᛶᲇᲇᛲ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ;
    }
}
