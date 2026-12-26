package yyds;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᲇᲀᛱᛳ extends FilterInputStream {
    public long ᛲᛲᛸᲈ;
    public final int ᛴᛱᛲᛵ;

    public final void ᲈᛵᲇᛶ(long j) {
        long j2 = this.ᛲᛲᛸᲈ + j;
        this.ᛲᛲᛸᲈ = j2;
        long j3 = this.ᛴᛱᛲᛵ;
        if (j2 <= j3) {
            return;
        }
        throw new IllegalArgumentException(("WebDAV 文件超过 " + ((j3 / 1024) / 1024) + "MB").toString());
    }

    public ᲇᲀᛱᛳ(InputStream inputStream, long j) {
        super(inputStream);
        this.ᛴᛱᛲᛵ = (int) j;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = super.read(bArr, i, i2);
        if (i3 > 0) {
            ᲈᛵᲇᛶ(i3);
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i = super.read();
        if (i >= 0) {
            ᲈᛵᲇᛶ(1L);
        }
        return i;
    }
}
