package yyds;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛷᛶᲇᛸ implements ᛳᛵᛳᲁ {
    public final ᛳᲀᲁᛲ ᛲᛲᛸᲈ;
    public final InputStream ᛴᛱᛲᛵ;

    public ᛷᛶᲇᛸ(InputStream inputStream, ᛳᲀᲁᛲ r2) {
        this.ᛴᛱᛲᛵ = inputStream;
        this.ᛲᛲᛸᲈ = r2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.ᛴᛱᛲᛵ.close();
    }

    public final String toString() {
        return "source(" + this.ᛴᛱᛲᛵ + ')';
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛲᛲᛸᲈ;
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r7) throws IOException {
        try {
            this.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ();
            ᛶᛳᲁ r5 = r7.ᛳᲈᲁᛲ(1);
            int i = this.ᛴᛱᛲᛵ.read(r5.ᛶᛴᛵᲁ, r5.ᲇᛲᛲᛳ, (int) Math.min(8192L, 8192 - r5.ᲇᛲᛲᛳ));
            if (i != -1) {
                r5.ᲇᛲᛲᛳ += i;
                long j2 = i;
                r7.ᛲᛲᛸᲈ += j2;
                return j2;
            }
            if (r5.ᲈᛵᲇᛶ != r5.ᲇᛲᛲᛳ) {
                return -1L;
            }
            r7.ᛴᛱᛲᛵ = r5.ᛶᛴᛵᲁ();
            ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r5);
            return -1L;
        } catch (AssertionError e) {
            if (ᛷᲇᛵᛴ.ᛶᛴᛵᲁ(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }
}
