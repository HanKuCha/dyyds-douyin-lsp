package yyds;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲁᛱᛸᛳ extends FilterInputStream {
    public int ᛲᛲᛸᲈ;
    public final long ᛴᛱᛲᛵ;

    public ᲁᛱᛸᛳ(InputStream inputStream, long j) {
        super(inputStream);
        this.ᛴᛱᛲᛵ = j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int available() {
        return (int) Math.max(this.ᛴᛱᛲᛵ - ((long) this.ᛲᛲᛸᲈ), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read() {
        int i;
        i = super.read();
        ᲈᛵᲇᛶ(i >= 0 ? 1 : -1);
        return i;
    }

    public final void ᲈᛵᲇᛶ(int i) throws IOException {
        int i2 = this.ᛲᛲᛸᲈ;
        if (i >= 0) {
            this.ᛲᛲᛸᲈ = i2 + i;
            return;
        }
        long j = this.ᛴᛱᛲᛵ;
        if (j - ((long) i2) <= 0) {
            return;
        }
        throw new IOException("Failed to read all expected data, expected: " + j + ", but read: " + this.ᛲᛲᛸᲈ);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        i3 = super.read(bArr, i, i2);
        ᲈᛵᲇᛶ(i3);
        return i3;
    }
}
