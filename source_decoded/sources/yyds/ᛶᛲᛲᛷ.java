package yyds;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛲᛲᛷ extends ᲇᛲᲇᛸ {
    public boolean ᲀᛵᛵᲁ;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.ᲁᲈᲁᛶ) {
            return;
        }
        if (!this.ᲀᛵᛵᲁ) {
            ᲈᛵᲇᛶ(ᛲᛸᲈᲁ.ᛴᛱᛲᛵ);
        }
        this.ᲁᲈᲁᛶ = true;
    }

    @Override // yyds.ᲇᛲᲇᛸ, yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r5) throws IOException {
        if (this.ᲁᲈᲁᛶ) {
            ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
            return 0L;
        }
        if (this.ᲀᛵᛵᲁ) {
            return -1L;
        }
        long j2 = super.ᲈᛶᛱᛳ(8192L, r5);
        if (j2 != -1) {
            return j2;
        }
        this.ᲀᛵᛵᲁ = true;
        ᲈᛵᲇᛶ(ᛱᛳᛸᲈ.ᛲᛲᛸᲈ);
        return -1L;
    }
}
