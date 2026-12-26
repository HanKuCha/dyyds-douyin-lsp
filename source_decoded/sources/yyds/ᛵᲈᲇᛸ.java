package yyds;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᲇᛸ implements ᛳᛵᛳᲁ {
    public int ᛲᛲᛸᲈ;
    public final ᲁᛴᛸᛳ ᛴᛱᛲᛵ;
    public int ᛸᛳᛱᛷ;
    public int ᲀᛵᛵᲁ;
    public int ᲁᲈᲁᛶ;

    public ᛵᲈᲇᛸ(ᲁᛴᛸᛳ r1) {
        this.ᛴᛱᛲᛵ = r1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r9) throws IOException {
        int i;
        int i2;
        do {
            int i3 = this.ᛸᛳᛱᛷ;
            ᲁᛴᛸᛳ r8 = this.ᛴᛱᛲᛵ;
            if (i3 == 0) {
                r8.ᛵᛷᛶ(this.ᲀᛵᛵᲁ);
                this.ᲀᛵᛵᲁ = 0;
                if ((this.ᛲᛲᛸᲈ & 4) == 0) {
                    i = this.ᲁᲈᲁᛶ;
                    int i4 = ᛷᲇᛱᛳ.ᲁᲈᛳᛸ(r8);
                    this.ᛸᛳᛱᛷ = i4;
                    int i5 = r8.ᛸᛲᛵᲁ() & 255;
                    this.ᛲᛲᛸᲈ = r8.ᛸᛲᛵᲁ() & 255;
                    Logger logger = ᛶᛲᲀᲇ.ᛸᛳᛱᛷ;
                    if (logger.isLoggable(Level.FINE)) {
                        ᲈᲇᛱᲈ r3 = ᛴᛴᲁᛳ.ᛶᛴᛵᲁ;
                        logger.fine(ᛴᛴᲁᛳ.ᲈᛵᲇᛶ(true, this.ᲁᲈᲁᛶ, i4, i5, this.ᛲᛲᛸᲈ));
                    }
                    i2 = r8.ᛴᛱᛲᛵ() & Integer.MAX_VALUE;
                    this.ᲁᲈᲁᛶ = i2;
                    if (i5 != 9) {
                        throw new IOException(i5 + " != TYPE_CONTINUATION");
                    }
                }
            } else {
                long j2 = r8.ᲈᛶᛱᛳ(Math.min(8192L, i3), r9);
                if (j2 != -1) {
                    this.ᛸᛳᛱᛷ -= (int) j2;
                    return j2;
                }
            }
            return -1L;
        } while (i2 == i);
        ᛶᲀᲁᛲ.ᲀᛵᛵᲁ("TYPE_CONTINUATION streamId changed");
        return 0L;
    }
}
