package yyds;

import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᲈᛲᛸ extends FilterInputStream {
    public int ᛴᛱᛲᛵ;

    public ᛵᲈᛲᛸ(ᛵᛶᛲᲀ r1) {
        super(r1);
        this.ᛴᛱᛲᛵ = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        int i = this.ᛴᛱᛲᛵ;
        return i == Integer.MIN_VALUE ? super.available() : Math.min(i, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        super.mark(i);
        this.ᛴᛱᛲᛵ = i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (ᲈᛵᲇᛶ(1L) == -1) {
            return -1;
        }
        int i = super.read();
        ᲇᛲᛲᛳ(1L);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        super.reset();
        this.ᛴᛱᛲᛵ = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = ᲈᛵᲇᛶ(j);
        if (j2 == -1) {
            return 0L;
        }
        long jSkip = super.skip(j2);
        ᲇᛲᛲᛳ(jSkip);
        return jSkip;
    }

    public final void ᲇᛲᛲᛳ(long j) {
        int i = this.ᛴᛱᛲᛵ;
        if (i == Integer.MIN_VALUE || j == -1) {
            return;
        }
        this.ᛴᛱᛲᛵ = (int) (((long) i) - j);
    }

    public final long ᲈᛵᲇᛶ(long j) {
        int i = this.ᛴᛱᛲᛵ;
        if (i == 0) {
            return -1L;
        }
        return (i == Integer.MIN_VALUE || j <= ((long) i)) ? j : i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = (int) ᲈᛵᲇᛶ(i2);
        if (i3 == -1) {
            return -1;
        }
        int i4 = super.read(bArr, i, i3);
        ᲇᛲᛲᛳ(i4);
        return i4;
    }
}
