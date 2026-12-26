package yyds;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-83b7ec1ecbbe1810b79a985c7d0f22d1c55c0fe7dc20c763c97fdede64ccc52c */
/* JADX INFO: loaded from: classes_strings_decoded.dex */
public final class ᛶᛱᲀᛸ extends FilterInputStream {
    public int ᛲᛲᛸᲈ;
    public final byte ᛴᛱᛲᛵ;
    public static final byte[] ᲁᲈᲁᛶ = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
    public static final int ᛸᛳᛱᛷ = 31;

    public ᛶᛱᲀᛸ(InputStream inputStream, int i) {
        super(inputStream);
        if (i < -1 || i > 8) {
            ᛱᛶᲁᛸ.ᛸᛳᛱᛷ(ᲁᛴᛸᛱ.ᲁᲈᛳᛸ(i, "Cannot add invalid orientation: "));
            throw null;
        }
        this.ᛴᛱᛲᛵ = (byte) i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = this.ᛲᛲᛸᲈ;
        int i5 = ᛸᛳᛱᛷ;
        if (i4 > i5) {
            i3 = super.read(bArr, i, i2);
        } else if (i4 == i5) {
            bArr[i] = this.ᛴᛱᛲᛵ;
            i3 = 1;
        } else if (i4 < 2) {
            i3 = super.read(bArr, i, 2 - i4);
        } else {
            int iMin = Math.min(i5 - i4, i2);
            System.arraycopy(ᲁᲈᲁᛶ, this.ᛲᛲᛸᲈ - 2, bArr, i, iMin);
            i3 = iMin;
        }
        if (i3 > 0) {
            this.ᛲᛲᛸᲈ += i3;
        }
        return i3;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long jSkip = super.skip(j);
        if (jSkip > 0) {
            this.ᛲᛲᛸᲈ = (int) (((long) this.ᛲᛲᛸᲈ) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i;
        int i2;
        int i3 = this.ᛲᛲᛸᲈ;
        if (i3 < 2 || i3 > (i2 = ᛸᛳᛱᛷ)) {
            i = super.read();
        } else if (i3 == i2) {
            i = this.ᛴᛱᛲᛵ;
        } else {
            i = ᲁᲈᲁᛶ[i3 - 2] & 255;
        }
        if (i != -1) {
            this.ᛲᛲᛸᲈ++;
        }
        return i;
    }
}
