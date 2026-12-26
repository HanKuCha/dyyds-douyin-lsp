package yyds;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛲᲈᛶᛶ extends ᛵᲀᛵᲈ implements ᛳᛵᛳᲁ {
    public final ᛱᛷᲀᲇ ᛲᛲᛸᲈ;
    public final long ᲁᲈᲁᛶ;

    public ᛲᲈᛶᛶ(ᛱᛷᲀᲇ r1, long j) {
        this.ᛲᛲᛸᲈ = r1;
        this.ᲁᲈᲁᛶ = j;
    }

    @Override // yyds.ᛵᲀᛵᲈ, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return ᛳᲀᲁᛲ.ᛸᛲᛵᲁ;
    }

    @Override // yyds.ᛵᲀᛵᲈ
    public final ᛱᛷᲀᲇ ᛸᛲᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛵᲀᛵᲈ
    public final long ᲇᛲᛲᛳ() {
        return this.ᲁᲈᲁᛶ;
    }

    @Override // yyds.ᛵᲀᛵᲈ
    public final ᲁᛱᲁᛴ ᲇᛸᛵᛶ() {
        return new ᲁᛴᛸᛳ(this);
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r3) {
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }
}
