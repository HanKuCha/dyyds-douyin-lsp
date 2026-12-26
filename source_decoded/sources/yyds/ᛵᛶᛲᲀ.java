package yyds;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛵᛶᛲᲀ extends InputStream {
    public static final ArrayDeque ᲁᲈᲁᛶ = new ArrayDeque(0);
    public IOException ᛲᛲᛸᲈ;
    public ᛸᛵᲀᛷ ᛴᛱᛲᛵ;

    @Override // java.io.InputStream
    public final int available() {
        return this.ᛴᛱᛲᛵ.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.ᛴᛱᛲᛵ.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.ᛴᛱᛲᛵ.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        this.ᛴᛱᛲᛵ.getClass();
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.ᛴᛱᛲᛵ.read();
        } catch (IOException e) {
            this.ᛲᛲᛸᲈ = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.ᛴᛱᛲᛵ.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        try {
            return this.ᛴᛱᛲᛵ.skip(j);
        } catch (IOException e) {
            this.ᛲᛲᛸᲈ = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.ᛴᛱᛲᛵ.read(bArr);
        } catch (IOException e) {
            this.ᛲᛲᛸᲈ = e;
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.ᛴᛱᛲᛵ.read(bArr, i, i2);
        } catch (IOException e) {
            this.ᛲᛲᛸᲈ = e;
            throw e;
        }
    }
}
