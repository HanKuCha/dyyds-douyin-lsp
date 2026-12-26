package yyds;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛵᲁ implements ᛳᛵᛳᲁ {
    public final Inflater ᛲᛲᛸᲈ;
    public final ᲁᛴᛸᛳ ᛴᛱᛲᛵ;
    public boolean ᛸᛳᛱᛷ;
    public int ᲁᲈᲁᛶ;

    public ᛵᛶᛵᲁ(ᲁᛴᛸᛳ r1, Inflater inflater) {
        this.ᛴᛱᛲᛵ = r1;
        this.ᛲᛲᛸᲈ = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.ᛸᛳᛱᛷ) {
            return;
        }
        this.ᛲᛲᛸᲈ.end();
        this.ᛸᛳᛱᛷ = true;
        this.ᛴᛱᛲᛵ.close();
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final ᛳᲀᲁᛲ ᛶᛴᛵᲁ() {
        return this.ᛴᛱᛲᛵ.ᛴᛱᛲᛵ.ᛶᛴᛵᲁ();
    }

    @Override // yyds.ᛳᛵᛳᲁ
    public final long ᲈᛶᛱᛳ(long j, ᲀᛷᛴᛴ r10) throws IOException {
        long j2;
        Inflater inflater = this.ᛲᛲᛸᲈ;
        while (!this.ᛸᛳᛱᛷ) {
            try {
                ᛶᛳᲁ r9 = r10.ᛳᲈᲁᛲ(1);
                int iMin = (int) Math.min(8192L, 8192 - r9.ᲇᛲᛲᛳ);
                boolean zNeedsInput = inflater.needsInput();
                ᲁᛴᛸᛳ r4 = this.ᛴᛱᛲᛵ;
                if (zNeedsInput && !r4.ᲈᛵᲇᛶ()) {
                    ᛶᛳᲁ r3 = r4.ᛲᛲᛸᲈ.ᛴᛱᛲᛵ;
                    int i = r3.ᲇᛲᛲᛳ;
                    int i2 = r3.ᲈᛵᲇᛶ;
                    int i3 = i - i2;
                    this.ᲁᲈᲁᛶ = i3;
                    inflater.setInput(r3.ᛶᛴᛵᲁ, i2, i3);
                }
                int iInflate = inflater.inflate(r9.ᛶᛴᛵᲁ, r9.ᲇᛲᛲᛳ, iMin);
                int i4 = this.ᲁᲈᲁᛶ;
                if (i4 != 0) {
                    int remaining = i4 - inflater.getRemaining();
                    this.ᲁᲈᲁᛶ -= remaining;
                    r4.ᛵᛷᛶ(remaining);
                }
                if (iInflate > 0) {
                    r9.ᲇᛲᛲᛳ += iInflate;
                    j2 = iInflate;
                    r10.ᛲᛲᛸᲈ += j2;
                } else {
                    if (r9.ᲈᛵᲇᛶ == r9.ᲇᛲᛲᛳ) {
                        r10.ᛴᛱᛲᛵ = r9.ᛶᛴᛵᲁ();
                        ᲀᛱᲀᛲ.ᛶᛴᛵᲁ(r9);
                    }
                    j2 = 0;
                }
                if (j2 > 0) {
                    return j2;
                }
                if (inflater.finished() || inflater.needsDictionary()) {
                    return -1L;
                }
                if (r4.ᲈᛵᲇᛶ()) {
                    throw new EOFException("source exhausted prematurely");
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
        ᛱᛶᲁᛸ.ᲁᲈᛳᛸ("closed");
        return 0L;
    }
}
